package p000X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.presence.DefaultPresenceManager;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes7.dex */
public final class EN9 implements Observer {

    /* renamed from: $t */
    public final int f1695$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    @NeverInline
    public EN9(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f1695$t = i;
        this.A03 = obj4;
        this.A00 = obj;
        this.A02 = obj2;
        this.A01 = obj3;
    }

    @Override // androidx.lifecycle.Observer
    public /* bridge */ /* synthetic */ void onChanged(Object obj) {
        ThreadSummaryDataModel threadSummaryDataModel;
        MediatorLiveData mediatorLiveData;
        LiveData liveDataAU7;
        int i;
        C56K c56kB6u;
        String str;
        String str2;
        ThreadParticipant threadParticipant;
        Long lA0g;
        switch (this.f1695$t) {
            case 0:
                ThreadSummaryDataModel threadSummaryDataModel2 = (ThreadSummaryDataModel) obj;
                C24750yX.A0G(threadSummaryDataModel2, 0);
                ThreadSummary threadSummary = threadSummaryDataModel2.A00;
                if (threadSummary != null) {
                    C1720481f c1720481f = (C1720481f) this.A03;
                    LiveData liveData = (LiveData) this.A00;
                    C273418w c273418w = (C273418w) this.A02;
                    C273418w c273418w2 = (C273418w) this.A01;
                    ThreadKey threadKey = c1720481f.A02;
                    long jA0w = threadKey.A0w();
                    long jLongValue = -1;
                    if (threadKey.A12()) {
                        String str3 = ((FbUserSessionImpl) c1720481f.A01).A02;
                        ImmutableList immutableList = threadSummary.A1B;
                        C4GG c4ggA0e = C18N.A0e(immutableList);
                        while (true) {
                            if (c4ggA0e.hasNext()) {
                                threadParticipant = (ThreadParticipant) c4ggA0e.next();
                                String str4 = threadParticipant.A05.A0G.f3830id;
                                if (str4 == null || str4.equals(str3)) {
                                }
                            } else {
                                threadParticipant = (ThreadParticipant) AbstractC93744aC.A0g(immutableList, 0);
                            }
                        }
                        String str5 = threadParticipant.A05.A0G.f3830id;
                        jA0w = (str5 == null || (lA0g = AbstractC18180ln.A0g(str5)) == null) ? -1L : lA0g.longValue();
                    }
                    if (threadKey.A11()) {
                        Long l = threadSummary.A1Y;
                        if (l != null) {
                            jLongValue = l.longValue();
                        }
                    } else {
                        jLongValue = jA0w;
                    }
                    if (threadKey.A1L()) {
                        c56kB6u = C56K.A08;
                        C24750yX.A0D(c56kB6u);
                    } else {
                        c56kB6u = ((DefaultPresenceManager) ((C46M) C273418w.A0D(c273418w))).B6u(AbstractC93744aC.A0P(jLongValue), -1);
                    }
                    C81393qD c81393qD = (C81393qD) C273418w.A0D(c273418w2);
                    FbUserSession fbUserSession = c1720481f.A01;
                    EnumC28021Bz enumC28021Bz = c1720481f.A03;
                    if (C18N.A1X(C104234uA.A00(C81393qD.A01(c81393qD)), 72341444131625884L)) {
                        if (enumC28021Bz == EnumC28021Bz.A04) {
                            str = "inbox";
                            str2 = "an";
                        } else {
                            str = XplatRemoteAsset.UNKNOWN;
                            str2 = XplatRemoteAsset.UNKNOWN;
                        }
                        C81393qD.A02(fbUserSession, c81393qD, str, str2, ConstantsKt.CAMERA_ID_FRONT, 5, -1, C81393qD.A00(c81393qD, c56kB6u), jLongValue);
                    }
                    liveData.removeObserver(this);
                    break;
                }
                break;
            case 1:
                threadSummaryDataModel = (ThreadSummaryDataModel) obj;
                C24750yX.A0G(threadSummaryDataModel, 0);
                String str6 = threadSummaryDataModel.A02;
                int iHashCode = str6.hashCode();
                if (iHashCode == -960575498 ? str6.equals("DATA_NOT_EXIST") : iHashCode == 66247144 && str6.equals("ERROR")) {
                    mediatorLiveData = (MediatorLiveData) this.A00;
                    mediatorLiveData.removeSource((LiveData) this.A01);
                    liveDataAU7 = ((C113015Ro) C273418w.A0D(((C8WA) this.A03).A01)).AU7((ThreadKey) this.A02);
                    i = 16;
                    mediatorLiveData.addSource(liveDataAU7, new C56255Rz7(mediatorLiveData, i));
                    break;
                }
                ((LiveData) this.A00).setValue(threadSummaryDataModel);
                break;
            case 2:
                threadSummaryDataModel = (ThreadSummaryDataModel) obj;
                C24750yX.A0G(threadSummaryDataModel, 0);
                String str7 = threadSummaryDataModel.A02;
                int iHashCode2 = str7.hashCode();
                if (iHashCode2 == -960575498 ? str7.equals("DATA_NOT_EXIST") : iHashCode2 == 66247144 && str7.equals("ERROR")) {
                    mediatorLiveData = (MediatorLiveData) this.A00;
                    mediatorLiveData.removeSource((LiveData) this.A01);
                    liveDataAU7 = ((C113015Ro) C273418w.A0D(((C8WA) this.A03).A01)).AU7((ThreadKey) this.A02);
                    i = 17;
                    mediatorLiveData.addSource(liveDataAU7, new C56255Rz7(mediatorLiveData, i));
                    break;
                }
                ((LiveData) this.A00).setValue(threadSummaryDataModel);
                break;
        }
    }
}
