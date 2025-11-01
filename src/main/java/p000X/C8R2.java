package p000X;

import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.call.gen.CallParticipant;
import com.facebook.rsys.call.gen.ParticipantMediaState;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.8R2, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C8R2 {
    @NeverInline
    public static int A00(CallModel callModel) {
        return A0A(callModel, true).size();
    }

    public static final CallParticipant A01(CallModel callModel) {
        Object next;
        CallParticipant callParticipant = callModel.selfParticipant;
        if (!callParticipant.isCaller) {
            ArrayList arrayList = callModel.remoteParticipants;
            C24750yX.A0B(arrayList);
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((CallParticipant) next).isCaller) {
                    break;
                }
            }
            callParticipant = (CallParticipant) next;
            if (callParticipant == null) {
                throw AnonymousClass001.A0R("No caller is present in CallModel");
            }
        }
        return callParticipant;
    }

    public static final CallParticipant A02(CallModel callModel, String str) {
        Object next;
        if (C24750yX.areEqual(callModel.selfParticipant.userId, str)) {
            return callModel.selfParticipant;
        }
        ArrayList arrayList = callModel.remoteParticipants;
        C24750yX.A0B(arrayList);
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (C24750yX.areEqual(((CallParticipant) next).userId, str)) {
                break;
            }
        }
        return (CallParticipant) next;
    }

    public static final CallParticipant A03(CallModel callModel, String str) {
        Object next;
        ArrayList arrayList = callModel.remoteParticipants;
        C24750yX.A0B(arrayList);
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (C24750yX.areEqual(((CallParticipant) next).userId, str)) {
                break;
            }
        }
        return (CallParticipant) next;
    }

    public static final ArrayList A04(CallModel callModel) {
        ArrayList arrayList;
        if (callModel == null) {
            arrayList = new ArrayList();
        } else {
            arrayList = new ArrayList();
            arrayList.add(callModel.selfParticipant.userId);
            ArrayList arrayList2 = callModel.remoteParticipants;
            C24750yX.A0B(arrayList2);
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(((CallParticipant) it.next()).userId);
            }
        }
        return arrayList;
    }

    public static final List A05(CallModel callModel) {
        if (callModel == null) {
            return C17700kr.A00;
        }
        ArrayList arrayListA1E = AbstractC16250gj.A1E(callModel.selfParticipant);
        ArrayList arrayList = callModel.remoteParticipants;
        C24750yX.A0B(arrayList);
        arrayListA1E.addAll(arrayList);
        return arrayListA1E;
    }

    public static final List A06(CallModel callModel) {
        if (callModel == null) {
            return C17700kr.A00;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = callModel.remoteParticipants;
        C24750yX.A0B(arrayList2);
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            String str = ((CallParticipant) it.next()).userId;
            C24750yX.A0B(str);
            arrayList.add(str);
        }
        return arrayList;
    }

    public static final List A07(CallModel callModel) {
        if (callModel == null) {
            return C17700kr.A00;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = callModel.remoteParticipants;
        C24750yX.A0B(arrayList2);
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            CallParticipant callParticipant = (CallParticipant) it.next();
            if (callParticipant.state == 7) {
                String str = callParticipant.userId;
                C24750yX.A0B(str);
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    public static final List A08(CallModel callModel) {
        if (callModel == null) {
            return C17700kr.A00;
        }
        ArrayList arrayListA1E = AbstractC16250gj.A1E(callModel.selfParticipant);
        ArrayList arrayList = callModel.remoteParticipants;
        C24750yX.A0B(arrayList);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            int i = ((CallParticipant) next).state;
            if (i == 6 || i == 7) {
                arrayList2.add(next);
            }
        }
        arrayListA1E.addAll(arrayList2);
        return arrayListA1E;
    }

    public static final List A09(CallModel callModel) {
        if (callModel == null) {
            return C17700kr.A00;
        }
        ArrayList arrayList = callModel.remoteParticipants;
        C24750yX.A0B(arrayList);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            int i = ((CallParticipant) next).state;
            if (i == 7 || i == 6) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList(AnonymousClass177.A1Q(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((CallParticipant) it2.next()).userId);
        }
        return arrayList3;
    }

    public static final List A0A(CallModel callModel, boolean z) {
        if (callModel == null) {
            return C17700kr.A00;
        }
        ArrayList arrayListA1E = z ? AbstractC16250gj.A1E(callModel.selfParticipant) : AnonymousClass001.A0t();
        ArrayList arrayList = callModel.remoteParticipants;
        C24750yX.A0B(arrayList);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((CallParticipant) next).state == 7) {
                arrayList2.add(next);
            }
        }
        arrayListA1E.addAll(arrayList2);
        return arrayListA1E;
    }

    @NeverInline
    public static final boolean A0B(CallModel callModel) {
        return callModel != null && callModel.callConnectedTimestampMs > 0;
    }

    public static final boolean A0C(CallModel callModel) {
        int i;
        if (callModel != null) {
            ArrayList arrayList = callModel.remoteParticipants;
            C24750yX.A0B(arrayList);
            if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    CallParticipant callParticipant = (CallParticipant) it.next();
                    ParticipantMediaState participantMediaState = callParticipant.mediaState;
                    if (participantMediaState != null && AbstractC185628o9.A01(participantMediaState) && ((i = callParticipant.state) == 6 || i == 7)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final boolean A0D(CallModel callModel) {
        if (callModel != null) {
            ArrayList arrayList = callModel.remoteParticipants;
            C24750yX.A0B(arrayList);
            if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((CallParticipant) it.next()).state == 7) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final boolean A0E(CallModel callModel) {
        if (callModel != null) {
            ArrayList arrayList = callModel.remoteParticipants;
            C24750yX.A0B(arrayList);
            if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    int i = ((CallParticipant) it.next()).state;
                    if (i == 6 || i == 7) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @NeverInline
    public static final boolean A0F(CallModel callModel) {
        if (callModel == null) {
            return false;
        }
        ParticipantMediaState participantMediaState = callModel.selfParticipant.mediaState;
        if (participantMediaState != null) {
            return AbstractC185628o9.A00(participantMediaState);
        }
        return true;
    }

    public static final boolean A0G(CallModel callModel) {
        return callModel != null && callModel.selfParticipant.state == 7;
    }

    public static final boolean A0H(CallModel callModel) {
        if (callModel == null) {
            return false;
        }
        ParticipantMediaState participantMediaState = callModel.selfParticipant.mediaState;
        if (participantMediaState != null) {
            return AbstractC185628o9.A01(participantMediaState);
        }
        return true;
    }

    public static final boolean A0I(CallModel callModel) {
        if (callModel != null) {
            ArrayList arrayList = callModel.remoteParticipants;
            C24750yX.A0B(arrayList);
            if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((CallParticipant) it.next()).state == 2) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final boolean A0J(CallModel callModel) {
        if (callModel != null) {
            ArrayList arrayList = callModel.remoteParticipants;
            C24750yX.A0B(arrayList);
            if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    int i = ((CallParticipant) it.next()).state;
                    if (i == 3 || i == 6) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final boolean A0K(CallModel callModel) {
        if (callModel != null) {
            if (A0H(callModel)) {
                return true;
            }
            ArrayList arrayList = callModel.remoteParticipants;
            C24750yX.A0B(arrayList);
            if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ParticipantMediaState participantMediaState = ((CallParticipant) it.next()).mediaState;
                    C24750yX.A0B(participantMediaState);
                    if (AbstractC185628o9.A01(participantMediaState)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @NeverInline
    public static final boolean A0L(CallModel callModel) {
        ArrayList arrayList;
        return (callModel == null || (arrayList = callModel.remoteParticipants) == null || arrayList.size() < 2) ? false : true;
    }

    public static final boolean A0M(CallModel callModel, boolean z) {
        if (callModel != null) {
            ArrayList arrayList = callModel.remoteParticipants;
            C24750yX.A0B(arrayList);
            if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    CallParticipant callParticipant = (CallParticipant) it.next();
                    if (!z || callParticipant.state == 7) {
                        ParticipantMediaState participantMediaState = callParticipant.mediaState;
                        C24750yX.A0B(participantMediaState);
                        if (AbstractC185628o9.A01(participantMediaState)) {
                            return true;
                        }
                    }
                }
            }
            ParticipantMediaState participantMediaState2 = callModel.selfParticipant.mediaState;
            C24750yX.A0B(participantMediaState2);
            if (AbstractC185628o9.A01(participantMediaState2) && (!z || callModel.selfParticipant.state == 7)) {
                return true;
            }
        }
        return false;
    }

    public static final String[] A0N(CallModel callModel) {
        int i = 0;
        if (callModel == null) {
            return new String[0];
        }
        int size = callModel.remoteParticipants.size() + 1;
        String[] strArr = new String[size];
        while (i < size) {
            String str = (i == 0 ? callModel.selfParticipant : (CallParticipant) callModel.remoteParticipants.get(i - 1)).userId;
            if (str == null) {
                C24750yX.A0F(str);
            }
            strArr[i] = str;
            i++;
        }
        return strArr;
    }
}
