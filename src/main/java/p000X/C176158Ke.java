package p000X;

import android.content.Context;
import android.os.Vibrator;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.call.gen.CallParticipant;
import com.facebook.rsys.callinfo.gen.UserProfile;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;

/* renamed from: X.8Ke */
/* loaded from: classes5.dex */
public final class C176158Ke extends AbstractC191338zW {
    public Vibrator A00;
    public Function0 A01;
    public boolean A02;
    public boolean A03;
    public final Context A04;
    public final FbUserSession A05;
    public final C191398zc A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final C273418w A0L;
    public final C1916791i A0M;
    public final C1916691h A0N;
    public final AnonymousClass921 A0O;
    public final C1916591g A0P;
    public final C1916391e A0Q;
    public final Set A0R;
    public final C0K4 A0S;
    public final C273418w A0T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C176158Ke(Context context, FbUserSession fbUserSession, String str) {
        super(str);
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(context, 2);
        this.A05 = fbUserSession;
        this.A04 = context;
        this.A0R = new LinkedHashSet();
        this.A0T = AbstractC29061Hl.A00(context, fbUserSession, 66018);
        this.A0F = AbstractC29061Hl.A00(context, fbUserSession, 67694);
        this.A0G = AbstractC29061Hl.A00(context, fbUserSession, 66075);
        this.A07 = AbstractC29061Hl.A00(context, fbUserSession, 66071);
        this.A0J = AbstractC29061Hl.A00(context, fbUserSession, 66477);
        this.A08 = AbstractC29061Hl.A00(context, fbUserSession, 68165);
        this.A0B = AbstractC29061Hl.A00(context, fbUserSession, 67469);
        this.A0I = C273518x.A00(83171);
        this.A0L = C273318u.A01(context, 16396);
        this.A0K = AbstractC29061Hl.A00(context, fbUserSession, 65971);
        this.A0C = AbstractC29061Hl.A00(context, fbUserSession, 67687);
        this.A0E = AbstractC29061Hl.A00(context, fbUserSession, 67015);
        this.A0D = C273318u.A01(context, 66397);
        this.A0A = AbstractC29061Hl.A00(context, fbUserSession, 66475);
        this.A09 = C273318u.A00(69391);
        this.A0H = C273318u.A00(66851);
        this.A06 = new C191398zc(this, 9);
        this.A0P = new C1916591g(this, 5);
        this.A0N = new C1916691h(this, 5);
        this.A0M = new C1916791i(this, 8);
        this.A0Q = new C1916391e(this, 2);
        this.A0O = new AnonymousClass921(this, 0);
        this.A0S = AnonymousClass016.A00(C0RG.A0C, new C186548qD(this, 19));
    }

    public static final C8HU A00(C176158Ke c176158Ke) {
        return (C8HU) c176158Ke.A0T.A00.get();
    }

    public static final String A01(Integer num) {
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return "effects";
        }
        if (iIntValue == 3) {
            return "backgrounds";
        }
        if (iIntValue == 1) {
            return "filters";
        }
        if (iIntValue == 2) {
            return "touch_up";
        }
        if (iIntValue == 4) {
            return "blur_background";
        }
        throw C18N.A16();
    }

    /* JADX WARN: Removed duplicated region for block: B:156:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x00e0 A[PHI: r11
      0x00e0: PHI (r11v8 boolean) = (r11v1 boolean), (r11v1 boolean), (r11v9 boolean) binds: [B:189:0x00af, B:193:0x00de, B:187:0x00ac] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:200:0x00f7 A[PHI: r11 r13 r14
      0x00f7: PHI (r11v7 boolean) = (r11v2 boolean), (r11v8 boolean) binds: [B:199:0x00f5, B:197:0x00f2] A[DONT_GENERATE, DONT_INLINE]
      0x00f7: PHI (r13v5 boolean) = (r13v0 boolean), (r13v6 boolean) binds: [B:199:0x00f5, B:197:0x00f2] A[DONT_GENERATE, DONT_INLINE]
      0x00f7: PHI (r14v6 boolean) = (r14v1 boolean), (r14v7 boolean) binds: [B:199:0x00f5, B:197:0x00f2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0116 A[PHI: r11 r13 r14
      0x0116: PHI (r11v6 boolean) = (r11v2 boolean), (r11v7 boolean) binds: [B:199:0x00f5, B:201:0x0114] A[DONT_GENERATE, DONT_INLINE]
      0x0116: PHI (r13v4 boolean) = (r13v0 boolean), (r13v5 boolean) binds: [B:199:0x00f5, B:201:0x0114] A[DONT_GENERATE, DONT_INLINE]
      0x0116: PHI (r14v5 boolean) = (r14v1 boolean), (r14v6 boolean) binds: [B:199:0x00f5, B:201:0x0114] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0119 A[PHI: r11 r12 r13 r14
      0x0119: PHI (r11v3 boolean) = (r11v6 boolean), (r11v7 boolean) binds: [B:203:0x0117, B:201:0x0114] A[DONT_GENERATE, DONT_INLINE]
      0x0119: PHI (r12v3 boolean) = (r12v6 boolean), (r12v7 boolean) binds: [B:203:0x0117, B:201:0x0114] A[DONT_GENERATE, DONT_INLINE]
      0x0119: PHI (r13v1 boolean) = (r13v4 boolean), (r13v5 boolean) binds: [B:203:0x0117, B:201:0x0114] A[DONT_GENERATE, DONT_INLINE]
      0x0119: PHI (r14v2 boolean) = (r14v5 boolean), (r14v6 boolean) binds: [B:203:0x0117, B:201:0x0114] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0124 A[PHI: r11 r12 r13 r14
      0x0124: PHI (r11v5 boolean) = (r11v3 boolean), (r11v6 boolean) binds: [B:205:0x0122, B:203:0x0117] A[DONT_GENERATE, DONT_INLINE]
      0x0124: PHI (r12v5 boolean) = (r12v3 boolean), (r12v6 boolean) binds: [B:205:0x0122, B:203:0x0117] A[DONT_GENERATE, DONT_INLINE]
      0x0124: PHI (r13v3 boolean) = (r13v1 boolean), (r13v4 boolean) binds: [B:205:0x0122, B:203:0x0117] A[DONT_GENERATE, DONT_INLINE]
      0x0124: PHI (r14v4 boolean) = (r14v2 boolean), (r14v5 boolean) binds: [B:205:0x0122, B:203:0x0117] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0210  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(C176158Ke c176158Ke) {
        boolean zA0C;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean zA0F = ((C8I7) c176158Ke.A0A.A00.get()).A0F();
        if (zA0F) {
            C273418w.A0G(c176158Ke.A09);
            if (C123985sb.A01(c176158Ke.A05)) {
                zA0C = true;
                if (!A00(c176158Ke).A0D()) {
                    zA0C = false;
                }
            }
        } else {
            zA0C = A00(c176158Ke).A0C();
        }
        C0M4 c0m4 = c176158Ke.A0F.A00;
        if (((C175608Hp) c0m4.get()).A01 == null) {
            z = false;
        } else {
            EffectItem effectItem = A00(c176158Ke).A05;
            String str = effectItem != null ? ((BaseItem) effectItem).A09 : null;
            EffectItem effectItem2 = ((C175608Hp) c0m4.get()).A01;
            z = true;
            if (!C24750yX.areEqual(str, effectItem2 != null ? ((BaseItem) effectItem2).A09 : null)) {
            }
        }
        if (!zA0C || z) {
            z2 = false;
        } else {
            EffectItem effectItem3 = A00(c176158Ke).A05;
            z2 = true;
            if ((effectItem3 != null ? ((BaseItem) effectItem3).A04 : null) != C8I3.BACKGROUND) {
            }
        }
        C80113nm c80113nm = ((AbstractC191338zW) c176158Ke).A00;
        CallModel callModel = (CallModel) ((C80023nd) c80113nm.AqB().invoke()).A00(CallModel.class);
        boolean z10 = false;
        if (callModel != null) {
            List listA05 = C8R2.A05(callModel);
            if ((listA05 instanceof Collection) && listA05.isEmpty()) {
                z10 = true;
            } else {
                Iterator it = listA05.iterator();
                while (it.hasNext()) {
                    UserProfile userProfile = ((CallParticipant) it.next()).userProfile;
                    int i = userProfile.capabilities;
                    Integer numValueOf = Integer.valueOf(i);
                    long j = userProfile.capabilities2;
                    Long lValueOf = Long.valueOf(j);
                    if (numValueOf == null && lValueOf == null) {
                        break;
                    }
                    if (!Capabilities.A01.A03(new long[]{numValueOf != null ? i : 0L, lValueOf != null ? j : 0L}).A00(111)) {
                        break;
                    }
                }
                z10 = true;
            }
        }
        if (zA0F || !((C177158Rg) c176158Ke.A0D.A00.get()).A09()) {
            z3 = false;
            if (zA0F) {
                C0M4 c0m4A0I = AbstractC165607oQ.A0I(c176158Ke.A09);
                FbUserSession fbUserSession = c176158Ke.A05;
                if (C123985sb.A01(fbUserSession)) {
                    long size = ((C175608Hp) c0m4.get()).A0D.size();
                    c0m4A0I.get();
                    if (size >= C18N.A0B(C1CO.A0B(fbUserSession, 0), 36595376224733962L)) {
                        z4 = true;
                        if (!zA0F) {
                            z5 = true;
                            if (((C177158Rg) c176158Ke.A0D.A00.get()).A07()) {
                                c176158Ke.A0H.A00.get();
                                C24750yX.A0G(c176158Ke.A05, 0);
                                z6 = true;
                                if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325222777051340L)) {
                                    z6 = false;
                                    if (z4) {
                                        z7 = ((C175608Hp) c0m4.get()).A01 != null;
                                    }
                                }
                            }
                        }
                    }
                    z5 = false;
                    if (!z4) {
                    }
                }
                z4 = false;
                z5 = false;
                if (!z4) {
                }
            }
        } else {
            z3 = true;
            if (!z10) {
            }
        }
        ArrayList arrayList = new ArrayList();
        C189878wz c189878wz = new C189878wz(A00(c176158Ke).A0E());
        if (z3) {
            arrayList.add(c189878wz);
        }
        C189898x1 c189898x1 = new C189898x1(z);
        if (z7) {
            arrayList.add(c189898x1);
        }
        C189888x0 c189888x0 = new C189888x0(zA0C && !((z6 && z2) || (z7 && z)));
        if (z4) {
            arrayList.add(c189888x0);
        }
        C189908x2 c189908x2 = new C189908x2(z2);
        if (z6) {
            arrayList.add(c189908x2);
        }
        C8x3 c8x3 = new C8x3(A00(c176158Ke).A0D());
        if (z5) {
            arrayList.add(c8x3);
        }
        C0M4 c0m42 = c176158Ke.A0J.A00;
        if (((InterfaceC22287Aj7) c0m42.get()).D8x() || ((C8HQ) ((InterfaceC22287Aj7) c0m42.get())).A07 < 2) {
            z8 = false;
        } else {
            z8 = true;
            if (c176158Ke.A02) {
            }
        }
        C0M4 c0m43 = c176158Ke.A0G.A00;
        if (!((C8JB) c0m43.get()).A0O() || (!(AbstractC165617oR.A0N(c176158Ke.A07).A07 == C0RG.A00 || C8r5.A00(c80113nm)) || AbstractC165607oQ.A0l(c0m43).A0P())) {
            z9 = false;
        } else if (!C8R2.A0H((CallModel) AbstractC165607oQ.A0u(c80113nm).A00(CallModel.class))) {
            C189528wK c189528wK = (C189528wK) AbstractC165607oQ.A0u(c80113nm).A00(C189528wK.class);
            if ((c189528wK != null ? c189528wK.A00 : null) == C93O.A03) {
            }
        } else if (!AbstractC185248nT.A01(c80113nm) && !AbstractC165627oS.A0g(c176158Ke.A0B).A08 && !z8) {
            C273418w.A0G(((C175548Hi) C273418w.A0D(c176158Ke.A0I)).A01);
            z9 = true;
            if (arrayList.isEmpty()) {
            }
        }
        ((C8JB) c0m43.get()).A09 = z9;
        if (z9) {
            Set set = c176158Ke.A0R;
            if (!set.contains("sidebar")) {
                C191188zH c191188zH = (C191188zH) AbstractC165627oS.A0m(c176158Ke.A0K);
                if (!C191188zH.A04(c191188zH)) {
                    AbstractC165637oT.A0n().A04(c191188zH.A01, "ar_effects_entry_point_impression", "sidebar");
                }
                set.add("sidebar");
            }
        }
        c176158Ke.A0a(new C189868wy(arrayList, z9, ((C8GR) ((InterfaceC22289Aj9) c176158Ke.A08.A00.get())).A02 == 2));
    }

    public static final void A03(C176158Ke c176158Ke, boolean z) {
        if (!z || c176158Ke.A03) {
            return;
        }
        C0M4 c0m4A0I = AbstractC165607oQ.A0I(c176158Ke.A0H);
        FbUserSession fbUserSession = c176158Ke.A05;
        if (C18N.A1X(C1CO.A0A(fbUserSession), 36325222777116877L)) {
            c176158Ke.A03 = true;
            A14.A00(fbUserSession, new AAY(c176158Ke), (A14) C273318u.A05(c176158Ke.A04, 69423), C8I3.BLUR_BACKGROUND, C18O.A0k(C1CO.A09(c0m4A0I), 36888172730582801L), null, true);
        }
    }
}
