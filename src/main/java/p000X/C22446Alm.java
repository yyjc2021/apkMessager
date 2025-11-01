package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.integrity.frx.proactivewarning.model.ProactiveWarningInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.rollcall.presentation.viewer.model.ContributionReactionsViewState;
import com.facebook.messaging.sharedalbum.model.SharedAlbumArgs;
import com.facebook.messaging.sharedalbum.viewstate.SharedAlbumViewState;
import com.facebook.messaging.wearable.plugins.hera.impl.HeraMessengerPluginImplementation;
import com.facebook.messaging.wellbeing.supportinclusion.plugins.proactivewarning.bannercta.ProactiveWarningOpenThreadBannerCtaHandlerImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.user.model.User;
import com.facebook.widget.text.BetterTextView;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.wearable.warp.core.utils.logging.WarpLog;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Alm */
/* loaded from: classes6.dex */
public final class C22446Alm extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f919$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22446Alm(Object obj, int i) {
        super(2);
        this.f919$t = i;
        this.A00 = obj;
    }

    public static Object A00(Object obj, Object obj2) {
        C24750yX.A0I(obj2, obj);
        C23941BRs c23941BRs = (C23941BRs) obj;
        C23941BRs c23941BRs2 = (C23941BRs) obj2;
        String str = c23941BRs2.A01;
        int i = 268435460;
        if (!C24750yX.areEqual(str, "") || c23941BRs2.A00 != 268435460) {
            String str2 = c23941BRs.A01;
            if (!C24750yX.areEqual(str2, "") || c23941BRs.A00 != 268435460) {
                if (!C24750yX.areEqual(str2, "") || !C24750yX.areEqual(str, "")) {
                    return null;
                }
                if (AbstractC22352AkD.A0y("\\s+").A04(AbstractC93744aC.A0r(""), 0).size() < 4) {
                    i = 268435459;
                }
            }
        }
        return new C23941BRs("", i, 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0055 A[PHI: r2 r26 r31
      0x0055: PHI (r2v3 long) = (r2v1 long), (r2v4 long) binds: [B:133:0x01ad, B:99:0x0053] A[DONT_GENERATE, DONT_INLINE]
      0x0055: PHI (r26v4 long) = (r26v2 long), (r26v5 long) binds: [B:133:0x01ad, B:99:0x0053] A[DONT_GENERATE, DONT_INLINE]
      0x0055: PHI (r31v2 int) = (r31v0 int), (r31v3 int) binds: [B:133:0x01ad, B:99:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01a5 A[PHI: r26
      0x01a5: PHI (r26v1 long) = (r26v0 long), (r26v7 long) binds: [B:127:0x01a1, B:93:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01ab A[PHI: r2 r26
      0x01ab: PHI (r2v1 long) = (r2v0 long), (r2v5 long) binds: [B:130:0x01a7, B:96:0x0049] A[DONT_GENERATE, DONT_INLINE]
      0x01ab: PHI (r26v2 long) = (r26v1 long), (r26v6 long) binds: [B:130:0x01a7, B:96:0x0049] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x004b  */
    /* JADX WARN: Type inference failed for: r6v1, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A01(Object obj, Object obj2, C22446Alm c22446Alm) {
        String str;
        long j;
        long j2;
        int i;
        Integer num;
        boolean z;
        ?? A1R;
        AbstractCollection abstractCollection;
        C23885BPm c23885BPm;
        C23885BPm c23885BPm2;
        C23885BPm c23885BPm3;
        C23885BPm c23885BPm4;
        BTQ btq = (BTQ) obj2;
        C23961BSy c23961BSy = (C23961BSy) obj;
        if ((btq == null || (c23885BPm4 = (C23885BPm) btq.A02) == null || (str = c23885BPm4.A04) == null) && (str = ((CVi) c22446Alm.A00).A06.A03) == null) {
            throw AnonymousClass001.A0O();
        }
        long j3 = (btq == null || (c23885BPm3 = (C23885BPm) btq.A02) == null) ? ((CVi) c22446Alm.A00).A06.A00 : c23885BPm3.A01;
        if (btq == null || (c23885BPm2 = (C23885BPm) btq.A02) == null) {
            j = 0;
            if (btq == null) {
                j2 = 0;
                if (btq != null) {
                    c23885BPm = (C23885BPm) btq.A02;
                    if (c23885BPm == null) {
                        i = c23885BPm.A00;
                    } else {
                        i = 0;
                        if (btq == null) {
                            num = C0RG.A01;
                        }
                    }
                    num = (Integer) btq.A01;
                    if (num == null) {
                    }
                }
            }
            CVi cVi = (CVi) c22446Alm.A00;
            Integer num2 = cVi.A06.A02;
            if (c23961BSy == null) {
                z = c23961BSy.A00;
            }
            if (btq != null || (abstractCollection = (AbstractCollection) btq.A00) == null) {
                A1R = C17700kr.A00;
            } else {
                A1R = AnonymousClass177.A1R(abstractCollection);
                Iterator it = abstractCollection.iterator();
                while (it.hasNext()) {
                    C23888BPp c23888BPp = (C23888BPp) it.next();
                    String str2 = c23888BPp.A08;
                    String str3 = str2;
                    if (str2 == null) {
                        str3 = "";
                    }
                    String str4 = c23888BPp.A07;
                    String str5 = c23888BPp.A0D;
                    String str6 = str5;
                    if (str5 == null) {
                        str6 = "";
                    }
                    String strA04 = ((C0C9) C273418w.A0D(cVi.A04)).A04(c23888BPp.A05, c23888BPp.A0F, c23888BPp.A0E, false);
                    String str7 = c23888BPp.A0A;
                    Context context = cVi.A00;
                    Uri uriA00 = AbstractC203169kJ.A00(context, c23888BPp.A06);
                    int i2 = c23888BPp.A01;
                    int i3 = c23888BPp.A00;
                    Uri uriA002 = AbstractC203169kJ.A00(context, c23888BPp.A0C);
                    boolean zAreEqual = C24750yX.areEqual(c23888BPp.A0B, "video/mp4");
                    long j4 = c23888BPp.A02;
                    String strValueOf = String.valueOf(D4B.A00.A00(cVi.A00, j4));
                    String string = context.getString(2132018551);
                    C273418w.A0G(cVi.A05);
                    boolean zA1X = C18N.A1X(C1CO.A0B(cVi.A03, 0), 36320811845763945L);
                    ContributionReactionsViewState contributionReactionsViewState = new ContributionReactionsViewState(ImmutableListMultimap.A00());
                    boolean zA1X2 = C18N.A1X(C273418w.A09(cVi.A05), 36320811846353778L);
                    Integer num3 = C0RG.A00;
                    EnumC34141dR enumC34141dR = EnumC34141dR.A1K;
                    if (str5 == null) {
                        str5 = "";
                    }
                    Long l = c23888BPp.A04;
                    long jLongValue = l != null ? l.longValue() : 0L;
                    String str8 = c23888BPp.A09;
                    C18O.A1N(str4, 2, str7);
                    C24750yX.A0G(num3, 22);
                    C23902BQf c23902BQf = new C23902BQf();
                    c23902BQf.A0E = str3;
                    c23902BQf.A0D = str4;
                    c23902BQf.A0I = str6;
                    c23902BQf.A0A = strA04;
                    c23902BQf.A0F = str7;
                    c23902BQf.A04 = uriA00;
                    c23902BQf.A01 = i2;
                    c23902BQf.A00 = i3;
                    c23902BQf.A05 = uriA002;
                    c23902BQf.A0J = zAreEqual;
                    c23902BQf.A0G = strValueOf;
                    c23902BQf.A0H = string;
                    c23902BQf.A07 = contributionReactionsViewState;
                    c23902BQf.A0Q = zA1X;
                    c23902BQf.A0L = zA1X2;
                    c23902BQf.A0P = true;
                    c23902BQf.A0N = true;
                    c23902BQf.A09 = num3;
                    c23902BQf.A0O = true;
                    c23902BQf.A06 = enumC34141dR;
                    c23902BQf.A02 = j4;
                    c23902BQf.A0M = true;
                    c23902BQf.A0K = true;
                    c23902BQf.A0B = str5;
                    c23902BQf.A08 = num3;
                    c23902BQf.A03 = jLongValue;
                    c23902BQf.A0C = str8;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    A1R.add(c23902BQf);
                }
            }
            AbstractC22361AkM.A0z(6, num, num2, A1R);
            BQU bqu = new BQU();
            bqu.A06 = str;
            bqu.A02 = j3;
            bqu.A01 = j;
            bqu.A03 = j2;
            bqu.A00 = i;
            bqu.A05 = num;
            bqu.A04 = num2;
            bqu.A07 = A1R;
            bqu.A08 = z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return bqu;
        }
        j = c23885BPm2.A02;
        C23885BPm c23885BPm5 = (C23885BPm) btq.A02;
        if (c23885BPm5 != null) {
            j2 = c23885BPm5.A03;
        }
        c23885BPm = (C23885BPm) btq.A02;
        if (c23885BPm == null) {
        }
        num = (Integer) btq.A01;
        if (num == null) {
        }
        CVi cVi2 = (CVi) c22446Alm.A00;
        Integer num22 = cVi2.A06.A02;
        if (c23961BSy == null) {
        }
        if (btq != null) {
            A1R = C17700kr.A00;
        }
        AbstractC22361AkM.A0z(6, num, num22, A1R);
        BQU bqu2 = new BQU();
        bqu2.A06 = str;
        bqu2.A02 = j3;
        bqu2.A01 = j;
        bqu2.A03 = j2;
        bqu2.A00 = i;
        bqu2.A05 = num;
        bqu2.A04 = num22;
        bqu2.A07 = A1R;
        bqu2.A08 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bqu2;
    }

    public static Object A02(Object obj, Object obj2, C22446Alm c22446Alm) {
        InterfaceC163557ke interfaceC163557keA00;
        List list = (List) obj2;
        if (obj == null && list != null) {
            G5s g5s = (G5s) c22446Alm.A00;
            ArrayList arrayListA1R = AnonymousClass177.A1R(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                User userA0Z = C18N.A0Z(it);
                String strA0z = AbstractC22353AkE.A0z(userA0Z);
                if (strA0z == null || strA0z.length() == 0) {
                    interfaceC163557keA00 = null;
                } else {
                    C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
                    AnonymousClass572 anonymousClass572 = new AnonymousClass572();
                    anonymousClass572.A03(((C36571hz) C273418w.A0D(g5s.A06)).A0Q(userA0Z));
                    c1083656wA0c.A03 = anonymousClass572.A00();
                    c1083656wA0c.A00 = AbstractC22358AkJ.A0B(userA0Z);
                    c1083656wA0c.A08(strA0z);
                    c1083656wA0c.A07(!userA0Z.A0C() ? null : AbstractC165617oR.A0t(AbstractC93744aC.A06(g5s.A07), userA0Z.A1S, AbstractC93744aC.A06(g5s.A07).getString(2132024214), 2132031804));
                    c1083656wA0c.A05(AbstractC165627oS.A0o(g5s.A04));
                    c1083656wA0c.A04 = new Gv2(userA0Z, g5s, 29);
                    interfaceC163557keA00 = c1083656wA0c.A00();
                }
                arrayListA1R.add(interfaceC163557keA00);
            }
            EVW evw = g5s.A0B;
            if (evw != null) {
                C34100G5g c34100G5g = evw.A00;
                if (c34100G5g == null) {
                    C24750yX.A0O("renderer");
                    throw C0RU.createAndThrow();
                }
                C34100G5g.A00(c34100G5g, arrayListA1R, false);
            }
        }
        return C0Es.A00;
    }

    public static Object A03(Object obj, Object obj2, C22446Alm c22446Alm) {
        String str;
        String str2;
        NotePromptResponse notePromptResponse = (NotePromptResponse) obj2;
        int iA01 = AnonymousClass001.A01(obj);
        boolean z = false;
        C24750yX.A0G(notePromptResponse, 0);
        C27365CtU c27365CtU = (C27365CtU) ((DUK) ((C24743Bki) c22446Alm.A00).A05).A00;
        if (c27365CtU.A04.Baj()) {
            String str3 = ((FbUserSessionImpl) c27365CtU.A03).A00;
            User user = notePromptResponse.A03;
            String str4 = user.A17;
            if (C24750yX.areEqual(str3, str4)) {
                C81433qH c81433qH = (C81433qH) C273418w.A0D(c27365CtU.A05);
                long j = notePromptResponse.A01;
                C24750yX.A0C(str4);
                Long lA0g = AbstractC18180ln.A0g(str4);
                c81433qH.A0C(j, lA0g != null ? lA0g.longValue() : 0L, false, iA01);
                B4R.A0B.A00(c27365CtU.A04, notePromptResponse, c27365CtU.A07, c27365CtU.A09);
            } else if (user.A1m) {
                boolean zAreEqual = C24750yX.areEqual(str4, notePromptResponse.A02.A06.A17);
                C81433qH c81433qH2 = (C81433qH) C273418w.A0D(c27365CtU.A05);
                long j2 = notePromptResponse.A01;
                C24750yX.A0C(str4);
                Long lA0g2 = AbstractC18180ln.A0g(str4);
                long jLongValue = lA0g2 != null ? lA0g2.longValue() : 0L;
                if (zAreEqual && ((str2 = notePromptResponse.A04) == null || str2.length() == 0)) {
                    z = true;
                }
                c81433qH2.A0C(j2, jLongValue, z, iA01);
                if (zAreEqual && ((str = notePromptResponse.A04) == null || str.length() == 0)) {
                    C27365CtU.A00(c27365CtU, user);
                } else {
                    C22416AlG.A0D(notePromptResponse, c27365CtU, c27365CtU.A02, 5);
                }
            }
        }
        return C0Es.A00;
    }

    public static Object A04(Object obj, Object obj2, C22446Alm c22446Alm) {
        C120955my c120955my = (C120955my) obj2;
        C0BU c0bu = (C0BU) obj;
        C24750yX.A0I(c120955my, c0bu);
        C24563Bho c24563Bho = (C24563Bho) c22446Alm.A00;
        FbUserSession fbUserSession = c24563Bho.A00;
        User user = (User) c0bu.A01;
        C29Y c29y = C29X.A02;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(80.0d);
        Integer num = C0RG.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(C61692qy.A01(C61682qx.A00(null, num, 0, jDoubleToRawLongBits), C0RG.A1G, new C22477AmH(4, c24563Bho, user), 2), num, new C22477AmH(5, c24563Bho, user));
        C41681s6 c41681s6 = c120955my.A00;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C53402Zq c53402ZqA0g = AbstractC22354AkF.A0g(fbUserSession, c41681s62);
        c53402ZqA0g.A2S(user.A0n);
        MigColorScheme migColorScheme = c24563Bho.A01;
        c53402ZqA0g.A2R(migColorScheme);
        c53402ZqA0g.A2Q(AbstractC53282Ze.A0A);
        AbstractC22354AkF.A1N(c2h4A0V, c53402ZqA0g);
        C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s62, migColorScheme, 0);
        c2heA0n.A2q(AbstractC22353AkE.A0z(user));
        c2heA0n.A2Z();
        c2heA0n.A2U();
        c2heA0n.A2S();
        c2heA0n.A2g(2);
        c2heA0n.A2R();
        AbstractC93744aC.A1H(c2h4A0V, c2heA0n);
        return C2H5.A0E(c41681s6, c2h4A0V, c29xA0Y);
    }

    public static Object A05(Object obj, Object obj2, C22446Alm c22446Alm) {
        C31775EtA c31775EtA = (C31775EtA) obj2;
        Map map = (Map) obj;
        C24750yX.A0G(map, 1);
        if (c31775EtA == null) {
            c31775EtA = new C31775EtA(null, null, null, null, null, null, null, null, 0, 32767, false, false, false, false, false, false, false);
        }
        F34 f34 = (F34) c22446Alm.A00;
        HRK c31773Et8 = (HRK) map.get(((F3B) f34.A0E.getValue()).A00);
        if (c31773Et8 == null) {
            c31773Et8 = new C31773Et8(null, null, null, null, null, null, null, null, null, null, null, null, null, C05A.A0E(), 0, 0, 0, false, false, false, false, false, false, false, false, false, false, false, false, false);
        }
        InterfaceC36379HQe c9i2 = (InterfaceC36379HQe) map.get(((C9RT) f34.A0F.getValue()).A02);
        if (c9i2 == null) {
            c9i2 = new C9I2(null, null, null, 15, false, false);
        }
        return C31775EtA.A00(c31775EtA, c31773Et8, c9i2, null, null, null, null, 0, 20479, false, false, false, false, false, false, false);
    }

    public static Object A06(Object obj, Object obj2, C22446Alm c22446Alm) {
        SharedAlbumViewState sharedAlbumViewState = (SharedAlbumViewState) obj2;
        int iA06 = AbstractC22360AkL.A06(obj, sharedAlbumViewState);
        C27000CnC c27000CnC = ((C24423BfY) c22446Alm.A00).A01;
        long j = sharedAlbumViewState.A02;
        String str = sharedAlbumViewState.A05;
        C24750yX.A0G(str, 1);
        B5R b5r = c27000CnC.A00;
        ThreadKey threadKey = b5r.A03;
        if (threadKey != null) {
            SharedAlbumArgs sharedAlbumArgs = new SharedAlbumArgs(threadKey, C0RG.A00, str, j);
            FbUserSession fbUserSession = b5r.A00;
            String str2 = "fbUserSession";
            if (fbUserSession != null) {
                Context contextRequireContext = b5r.requireContext();
                InterfaceC875145m interfaceC875145m = b5r.A01;
                if (interfaceC875145m == null) {
                    str2 = "contentViewManager";
                } else {
                    AbstractC26507Ceg.A00(contextRequireContext, AbstractC22355AkG.A0C(b5r), fbUserSession, interfaceC875145m, sharedAlbumArgs);
                    C22470AmA c22470AmAA0Y = AbstractC22357AkI.A0Y(b5r.A07);
                    if (b5r.A00 != null) {
                        ThreadKey threadKey2 = b5r.A03;
                        if (threadKey2 != null) {
                            C22470AmA.A07(threadKey2, c22470AmAA0Y, "click", "album_row", iA06, j, true);
                            return C0Es.A00;
                        }
                        C24750yX.A0O("threadKey");
                    }
                }
            }
            C24750yX.A0O(str2);
        } else {
            C24750yX.A0O("threadKey");
        }
        throw C0RU.createAndThrow();
    }

    public static Object A07(Object obj, Object obj2, C22446Alm c22446Alm) {
        int iA01 = AnonymousClass001.A01(obj2);
        String strA0w = AbstractC22356AkH.A0w(obj);
        C51240OoF c51240OoF = (C51240OoF) ((HeraMessengerPluginImplementation) c22446Alm.A00).A0a.getValue();
        if (c51240OoF != null) {
            WarpLog.Companion.m486w(AbstractC50862Ofx.A00(13), AbstractC10760Rg.A0F(iA01, "Applink error received: error=", AbstractC36434HSp.A00(14), strA0w), (Throwable) null);
            if (iA01 == 6) {
                C51240OoF.A03(c51240OoF, c51240OoF.A05 ? new Pbb(false) : new PbZ(false));
                C51240OoF.A02(c51240OoF);
            }
        }
        return C0Es.A00;
    }

    public static Object A08(Object obj, C22446Alm c22446Alm) {
        int iIntValue;
        Number number = (Number) obj;
        if (number != null && ((iIntValue = number.intValue()) == 4 || iIntValue == 0)) {
            C8I7 c8i7 = (C8I7) c22446Alm.A00;
            c8i7.A08 = false;
            if (c8i7.A0F()) {
                C8I7.A03(C8I9.A02, c8i7, true);
            }
            C2WE c2we = (C2WE) C273418w.A0D(c8i7.A0F);
            ((AbstractC36548HYb) c2we.A0D.getValue()).AEA();
            c2we.A0C.clear();
            c2we.A00 = null;
            c2we.A03 = false;
            C208729vu c208729vu = c2we.A01;
            if (c208729vu != null) {
                c208729vu.A00();
            }
        }
        return C0Es.A00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0170  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final AnonymousClass271 A09(C81583qW c81583qW, long j) {
        String str;
        int i;
        C1282862g c1282862g;
        int iA03;
        int iA02;
        C53G c53gA0E;
        String strValueOf;
        C49302Fg c49302FgA2N;
        C24750yX.A0G(c81583qW, 0);
        C25078Bq7 c25078Bq7 = (C25078Bq7) this.A00;
        InterfaceC164647mX interfaceC164647mX = c25078Bq7.A04;
        boolean z = interfaceC164647mX instanceof C113945We;
        CallerContext callerContextA00 = z ? C25078Bq7.A09 : C25078Bq7.A08;
        if (!z) {
            if (interfaceC164647mX instanceof C5WZ) {
                str = ((AbstractC187088rA) interfaceC164647mX).A08;
            }
            i = 2132035555;
            if (interfaceC164647mX instanceof C5WZ) {
                i = 2132017784;
            }
            c1282862g = (C1282862g) C2J4.A00(c81583qW, new C22371AkX(20, c81583qW, c25078Bq7), new Object[]{interfaceC164647mX, c25078Bq7.A06});
            C4ZN c4zn = (C4ZN) C2J4.A00(c81583qW, new C22371AkX(21, c1282862g, c25078Bq7), new Object[]{interfaceC164647mX, c1282862g});
            iA03 = C49502Gb.A03(j);
            iA02 = C49502Gb.A02(j);
            c53gA0E = AbstractC165607oQ.A0E();
            c53gA0E.A0J = true;
            c53gA0E.A01(InterfaceC84623wX.A0B);
            c53gA0E.A03(251658240);
            ((HTF) c53gA0E).A05 = null;
            ((HTF) c53gA0E).A04 = null;
            ((HTF) c53gA0E).A0A = c4zn;
            if (iA03 > 0 && iA03 < Integer.MAX_VALUE && iA02 > 0 && iA02 < Integer.MAX_VALUE) {
                ((HTF) c53gA0E).A07 = C8AF.A01(iA03, iA02);
            }
            C29Y c29y = C29X.A02;
            C29X c29xA0W = AbstractC22360AkL.A0W(null, new C22439Ald(c25078Bq7, 3), 2);
            C41681s6 c41681s6AgU = c81583qW.AgU();
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
            C41681s6 c41681s6 = c2h4A0V.A00;
            C53E c53eA06 = C53C.A06(c41681s6);
            FbUserSession fbUserSession = c25078Bq7.A00;
            if (!z) {
                C24750yX.A0K(interfaceC164647mX, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.model.video.VideoMessage");
                strValueOf = String.valueOf(((C113945We) interfaceC164647mX).A00.A0C);
            } else if (interfaceC164647mX instanceof C5WZ) {
                ImmutableList immutableList = ((C5WZ) interfaceC164647mX).A01;
                strValueOf = !immutableList.isEmpty() ? ((Photo) immutableList.get(0)).A0H : null;
            }
            AbstractC22354AkF.A1G(c53eA06, strValueOf);
            c53eA06.A2T(callerContextA00);
            AbstractC165617oR.A18(c53eA06, c53gA0E);
            c53eA06.A2O(1.0f);
            c53eA06.A17(i);
            AbstractC22356AkH.A1B(c53eA06, c2h4A0V);
            if (z) {
                if (C18N.A1X(AbstractC93734aB.A0o(fbUserSession, 0), 72342998910444958L)) {
                    long j2 = ((C113945We) interfaceC164647mX).A00.A07;
                    C29X c29xA00 = C61682qx.A00(null, C0RG.A08, 0, AbstractC480029j.A05(c2h4A0V, 2132344911));
                    C2GD c2gd = C2GD.ABSOLUTE;
                    Integer num = C0RG.A0Y;
                    C29X c29xA0V = AbstractC22362AkN.A0V(C61692qy.A01(c29xA00, num, c2gd, 1), AbstractC165607oQ.A0s(num, 1, AbstractC480029j.A00(c2h4A0V)), 1, AbstractC480029j.A00(c2h4A0V));
                    C24894Bn9 c24894Bn9 = new C24894Bn9();
                    c24894Bn9.A00 = j2;
                    c24894Bn9.A01 = c29xA0V;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c49302FgA2N = c24894Bn9;
                } else {
                    C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
                    c49312FhA05.A0R();
                    c49312FhA05.A1v(AnonymousClass277.ALL, 0.0f);
                    c49312FhA05.A2R(C01892.msgr_ic_play_overlay_36dp);
                    c49312FhA05.A2T(ImageView.ScaleType.CENTER_INSIDE);
                    c49302FgA2N = c49312FhA05.A2N();
                }
                c2h4A0V.A00(c49302FgA2N);
            }
            if (c1282862g != null) {
                c2h4A0V.A00(new C9O6(AbstractC93754aD.A0O(), c1282862g, false, false));
            }
            return C2H5.A0Y(c41681s6AgU, c2h4A0V, c29xA0W);
        }
        C24750yX.A0K(interfaceC164647mX, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.model.video.VideoMessage");
        str = ((C113945We) interfaceC164647mX).A00.A0G;
        if (str != null) {
            C24750yX.A0F(callerContextA00);
            callerContextA00 = AbstractC40434JEd.A00(callerContextA00, str);
        }
        if (z) {
            i = 2132017804;
        } else {
            i = 2132035555;
            if (interfaceC164647mX instanceof C5WZ) {
            }
        }
        c1282862g = (C1282862g) C2J4.A00(c81583qW, new C22371AkX(20, c81583qW, c25078Bq7), new Object[]{interfaceC164647mX, c25078Bq7.A06});
        C4ZN c4zn2 = (C4ZN) C2J4.A00(c81583qW, new C22371AkX(21, c1282862g, c25078Bq7), new Object[]{interfaceC164647mX, c1282862g});
        iA03 = C49502Gb.A03(j);
        iA02 = C49502Gb.A02(j);
        c53gA0E = AbstractC165607oQ.A0E();
        c53gA0E.A0J = true;
        c53gA0E.A01(InterfaceC84623wX.A0B);
        c53gA0E.A03(251658240);
        ((HTF) c53gA0E).A05 = null;
        ((HTF) c53gA0E).A04 = null;
        ((HTF) c53gA0E).A0A = c4zn2;
        if (iA03 > 0) {
            ((HTF) c53gA0E).A07 = C8AF.A01(iA03, iA02);
        }
        C29Y c29y2 = C29X.A02;
        C29X c29xA0W2 = AbstractC22360AkL.A0W(null, new C22439Ald(c25078Bq7, 3), 2);
        C41681s6 c41681s6AgU2 = c81583qW.AgU();
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6AgU2);
        C41681s6 c41681s62 = c2h4A0V2.A00;
        C53E c53eA062 = C53C.A06(c41681s62);
        FbUserSession fbUserSession2 = c25078Bq7.A00;
        if (!z) {
        }
        AbstractC22354AkF.A1G(c53eA062, strValueOf);
        c53eA062.A2T(callerContextA00);
        AbstractC165617oR.A18(c53eA062, c53gA0E);
        c53eA062.A2O(1.0f);
        c53eA062.A17(i);
        AbstractC22356AkH.A1B(c53eA062, c2h4A0V2);
        if (z) {
        }
        if (c1282862g != null) {
        }
        return C2H5.A0Y(c41681s6AgU2, c2h4A0V2, c29xA0W2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        Function0 c22464Am4;
        C39194Iih c39194Iih;
        int i;
        Function0 c22464Am42;
        EnumC81693qi enumC81693qi;
        EnumC81693qi enumC81693qi2;
        C7RR c7rr;
        Function1 function1;
        boolean zValueOf;
        switch (this.f919$t) {
            case 0:
                return A05(obj2, obj, this);
            case 1:
                C80023nd c80023nd = (C80023nd) obj;
                C24750yX.A0G(c80023nd, 0);
                F34 f34 = (F34) this.A00;
                C31775EtA c31775EtA = f34.A09;
                CallModel callModel = (CallModel) c80023nd.A00(CallModel.class);
                boolean z = false;
                if (callModel != null && callModel.inCallState == 6) {
                    z = true;
                }
                F34.A02(C31775EtA.A00(c31775EtA, null, null, null, null, null, F34.A01(f34), 0, 32479, false, false, false, false, z, false, false), f34);
                return C0Es.A00;
            case 2:
            case 3:
            case 4:
            default:
                F3A f3a = (F3A) this.A00;
                f3a.A02.postValue(Boolean.valueOf(F3A.A02(f3a)));
                return C0Es.A00;
            case 5:
                return A08(obj2, this);
            case 6:
                if (C24750yX.areEqual(obj2, true)) {
                    ((C8JB) this.A00).A0I(C8JC.A08);
                }
                return C0Es.A00;
            case 7:
                List list = (List) obj2;
                if (list != null) {
                    C8JB c8jb = (C8JB) this.A00;
                    if (c8jb.A01 <= 1 && list.size() >= 2) {
                        C0M4 c0m4 = c8jb.A0h.A00;
                        ((MobileConfigUnsafeContext) C177198Rk.A00((C177198Rk) c0m4.get())).Ac4(36315236977878607L);
                        ((MobileConfigUnsafeContext) C177198Rk.A00((C177198Rk) c0m4.get())).Ac4(36318037296624947L);
                        ((MobileConfigUnsafeContext) C177198Rk.A00((C177198Rk) c0m4.get())).Ac4(36319403096292649L);
                    }
                    if (c8jb.A0E() == C8I3.THIRD_PARTY || c8jb.A0E() == C8I3.MULTIPEER) {
                        C8JB.A04(c8jb.A0E(), c8jb);
                    }
                    c8jb.A01 = list.size();
                }
                return C0Es.A00;
            case 8:
                C176158Ke.A03((C176158Ke) this.A00, AbstractC22359AkK.A1Y(obj2));
                return C0Es.A00;
            case 9:
                ((C8HQ) this.A00).A05((List) obj2);
                return C0Es.A00;
            case 10:
                C98W.A00((C98W) this.A00);
                return C0Es.A00;
            case 11:
            case 12:
                C175278Gb.A00((C175278Gb) this.A00);
                return C0Es.A00;
            case 13:
            case 14:
                C176138Kc.A06((C176138Kc) this.A00);
                return C0Es.A00;
            case 15:
                C176128Kb.A0D((C176128Kb) this.A00);
                return C0Es.A00;
            case 16:
                C176128Kb c176128Kb = (C176128Kb) this.A00;
                c176128Kb.A0e();
                C98I c98i = c176128Kb.A0c;
                c176128Kb.A0l.getValue();
                C176128Kb.A0A(c98i.A00);
                return C0Es.A00;
            case 17:
                C176128Kb.A07((C176128Kb) this.A00);
                return C0Es.A00;
            case 18:
            case 19:
                C80023nd c80023nd2 = (C80023nd) obj;
                C24750yX.A0G(c80023nd2, 0);
                C176118Ka c176118Ka = (C176118Ka) this.A00;
                AbstractC186988qx abstractC186988qx = c80023nd2.A00;
                if (abstractC186988qx != null) {
                    c176118Ka.A0P.CFc(abstractC186988qx);
                }
                return C0Es.A00;
            case 20:
                C8KZ.A01((C8KZ) this.A00);
                return C0Es.A00;
            case 21:
                C8KZ.A03((C8KZ) this.A00);
                return C0Es.A00;
            case 22:
                C8KY.A01((C8KY) this.A00);
                return C0Es.A00;
            case 23:
                C8GB.A00((C8GB) this.A00);
                return C0Es.A00;
            case 24:
                Number number = (Number) obj2;
                if (number != null && number.intValue() == 4) {
                    C8NP c8np = (C8NP) this.A00;
                    ((C4N0) c8np.A08.A00.get()).A04(c8np);
                }
                return C0Es.A00;
            case 25:
                return A00(obj2, obj);
            case 26:
                return A06(obj2, obj, this);
            case 27:
                SharedAlbumViewState sharedAlbumViewState = (SharedAlbumViewState) obj;
                ((C24696Bjx) this.A00).A03.Bv7(sharedAlbumViewState.A02, sharedAlbumViewState.A05, AbstractC22360AkL.A06(obj2, sharedAlbumViewState));
                return C0Es.A00;
            case 28:
                return A01(obj2, obj, this);
            case 29:
                C120955my c120955my = (C120955my) obj;
                BQQ bqq = (BQQ) obj2;
                C24750yX.A0I(c120955my, bqq);
                C58H c58hA05 = C58G.A05(c120955my.A00);
                c58hA05.A2P(new C1089959u(bqq, ((C24287BdM) this.A00).A01));
                return c58hA05.A2N();
            case 30:
                return A09((C81583qW) obj, ((C49502Gb) obj2).A00);
            case 31:
                AnonymousClass666 anonymousClass666 = (AnonymousClass666) obj2;
                C24750yX.A0G(anonymousClass666, 1);
                C183458kG c183458kG = (C183458kG) this.A00;
                anonymousClass666.A01(c183458kG.A01);
                anonymousClass666.setColorFilter(c183458kG.A00, PorterDuff.Mode.SRC_IN);
                c22464Am4 = new C22443Alj(anonymousClass666, 16);
                return new C2K7(c22464Am4);
            case 32:
                return A07(obj2, obj, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                MHY mhy = (MHY) obj;
                Function0 function0 = (Function0) obj2;
                boolean zA0Q = C24750yX.A0Q(0, mhy, function0);
                int iOrdinal = mhy.ordinal();
                if (iOrdinal == zA0Q) {
                    function1 = (Function1) this.A00;
                    zValueOf = Boolean.valueOf(zA0Q);
                } else {
                    if (iOrdinal != 2) {
                        if (iOrdinal != 0) {
                            throw C18N.A16();
                        }
                        return C0Es.A00;
                    }
                    function1 = (Function1) this.A00;
                    zValueOf = false;
                }
                function1.invoke(zValueOf);
                function0.invoke();
                return C0Es.A00;
            case 34:
                return A02(obj2, obj, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                ProactiveWarningInfo proactiveWarningInfo = (ProactiveWarningInfo) obj;
                ThreadSummary threadSummary = (ThreadSummary) obj2;
                C24750yX.A0I(proactiveWarningInfo, threadSummary);
                ProactiveWarningOpenThreadBannerCtaHandlerImplementation proactiveWarningOpenThreadBannerCtaHandlerImplementation = (ProactiveWarningOpenThreadBannerCtaHandlerImplementation) this.A00;
                CZC czc = (CZC) C273418w.A0D(proactiveWarningOpenThreadBannerCtaHandlerImplementation.A04);
                FbUserSession fbUserSession = proactiveWarningOpenThreadBannerCtaHandlerImplementation.A01;
                czc.A02(fbUserSession, threadSummary);
                CZC czc2 = (CZC) C273418w.A0D(proactiveWarningOpenThreadBannerCtaHandlerImplementation.A04);
                C141496jf c141496jfA01 = ((C141486je) C273418w.A0D(proactiveWarningOpenThreadBannerCtaHandlerImplementation.A07)).A01(fbUserSession, proactiveWarningOpenThreadBannerCtaHandlerImplementation.A08.A04);
                C24750yX.A0G(fbUserSession, 0);
                czc2.A02(fbUserSession, threadSummary);
                ((D9C) C273418w.A0D(czc2.A02)).A03(fbUserSession, threadSummary, EnumC113315Th.A0H, proactiveWarningInfo.A02);
                c141496jfA01.A05(C0RG.A00);
                return C0Es.A00;
            case 36:
                ProactiveWarningInfo proactiveWarningInfo2 = (ProactiveWarningInfo) obj;
                ThreadSummary threadSummary2 = (ThreadSummary) obj2;
                C24750yX.A0I(proactiveWarningInfo2, threadSummary2);
                ProactiveWarningOpenThreadBannerCtaHandlerImplementation proactiveWarningOpenThreadBannerCtaHandlerImplementation2 = (ProactiveWarningOpenThreadBannerCtaHandlerImplementation) this.A00;
                CZC czc3 = (CZC) C273418w.A0D(proactiveWarningOpenThreadBannerCtaHandlerImplementation2.A04);
                FbUserSession fbUserSession2 = proactiveWarningOpenThreadBannerCtaHandlerImplementation2.A01;
                czc3.A00(proactiveWarningOpenThreadBannerCtaHandlerImplementation2.A02.getChildFragmentManager(), fbUserSession2, ((C113325Ti) C273418w.A0D(proactiveWarningOpenThreadBannerCtaHandlerImplementation2.A06)).A00(fbUserSession2, threadSummary2, C0RG.A0C), proactiveWarningInfo2, threadSummary2, proactiveWarningOpenThreadBannerCtaHandlerImplementation2.A09, null);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C0A1 c0a1 = (C0A1) obj2;
                C24750yX.A0G(c0a1, 1);
                B4W b4w = (B4W) this.A00;
                b4w.A00 = AbstractC41561rs.A00(c0a1, true, true);
                B4W.A01(b4w);
                return C0A1.A01;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                Context context = (Context) obj;
                C24750yX.A0G(context, 0);
                CIL cil = (CIL) this.A00;
                return new C46536MEi(context, cil.A00, (NKm) obj2, new NGP(cil.A05, cil.A02, cil.A04, cil.A03), cil.A01);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                MWX mwx = (MWX) obj;
                C5GU c5gu = (C5GU) obj2;
                C24750yX.A0I(mwx, c5gu);
                return mwx.A00(c5gu, (List) this.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                BRR brr = (BRR) obj;
                Map map = (Map) obj2;
                C24750yX.A0I(brr, map);
                C104704vN c104704vN = (C104704vN) this.A00;
                C1BN.A0A();
                if (C18N.A1X(C1CO.A08(), 2342157271237533914L) && (c7rr = ((AbstractC22714AqG) c104704vN).A01.A04) != null) {
                    c7rr.A00 = brr;
                }
                c104704vN.A05.A06(brr, map);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return A03(obj2, obj, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                int iA06 = AbstractC22360AkL.A06(obj2, obj);
                C24651BjE c24651BjE = (C24651BjE) this.A00;
                C81443qI c81443qI = (C81443qI) AbstractC29061Hl.A06(c24651BjE.A02, 83213);
                C2KO c2ko = C2KO.A0k;
                EnumC131656Hr enumC131656Hr = c24651BjE.A01;
                if (obj instanceof BW8) {
                    enumC81693qi2 = EnumC81693qi.A0a;
                } else {
                    if (!(obj instanceof BW7)) {
                        throw AnonymousClass001.A0L("Unsupported type");
                    }
                    enumC81693qi2 = EnumC81693qi.A0Z;
                }
                C81443qI.A04(enumC81693qi2, c24651BjE.A00, enumC131656Hr, c2ko, c81443qI, null, null, null, C18N.A0l(iA06));
                c24651BjE.A05.invoke(obj);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                int iA062 = AbstractC22360AkL.A06(obj2, obj);
                C24651BjE c24651BjE2 = (C24651BjE) this.A00;
                C81443qI c81443qI2 = (C81443qI) AbstractC29061Hl.A06(c24651BjE2.A02, 83213);
                C2KO c2ko2 = C2KO.A0k;
                EnumC131656Hr enumC131656Hr2 = c24651BjE2.A01;
                if (obj instanceof BW8) {
                    enumC81693qi = EnumC81693qi.A0a;
                } else {
                    if (!(obj instanceof BW7)) {
                        throw AnonymousClass001.A0L("Unsupported type");
                    }
                    enumC81693qi = EnumC81693qi.A0Z;
                }
                c81443qI2.A09(enumC81693qi, c24651BjE2.A00, enumC131656Hr2, c2ko2, C18N.A0l(iA062));
                return C0Es.A00;
            case 44:
                return A04(obj2, obj, this);
            case 45:
                BetterTextView betterTextView = (BetterTextView) obj2;
                C24750yX.A0G(betterTextView, 1);
                float textSize = betterTextView.getTextSize();
                ColorStateList textColors = betterTextView.getTextColors();
                Typeface typeface = betterTextView.getTypeface();
                TextUtils.TruncateAt ellipsize = betterTextView.getEllipsize();
                int marqueeRepeatLimit = betterTextView.getMarqueeRepeatLimit();
                boolean zIsSelected = betterTextView.isSelected();
                boolean zIsHorizontalFadingEdgeEnabled = betterTextView.isHorizontalFadingEdgeEnabled();
                int gravity = betterTextView.getGravity();
                C127235z4 c127235z4 = (C127235z4) this.A00;
                betterTextView.setTextSize(2, c127235z4.A00);
                betterTextView.setTypeface(c127235z4.A01);
                betterTextView.setSingleLine(true);
                betterTextView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                betterTextView.setMarqueeRepeatLimit(-1);
                betterTextView.setSelected(true);
                betterTextView.setHorizontalFadingEdgeEnabled(true);
                betterTextView.setGravity(16);
                c22464Am42 = new C127325zD(textColors, typeface, ellipsize, betterTextView, textSize, marqueeRepeatLimit, gravity, zIsSelected, zIsHorizontalFadingEdgeEnabled);
                return new C2K7(c22464Am42);
            case 46:
                TextView textView = (TextView) obj2;
                C24750yX.A0G(textView, 1);
                C127235z4 c127235z42 = (C127235z4) this.A00;
                Integer num = c127235z42.A04;
                textView.setTextColor(num != null ? num.intValue() : c127235z42.A02.B7S());
                c22464Am4 = new C22464Am4(textView, 18);
                return new C2K7(c22464Am4);
            case 47:
                c39194Iih = (C39194Iih) obj2;
                C24750yX.A0G(c39194Iih, 1);
                C25256BtC c25256BtC = (C25256BtC) this.A00;
                MigColorScheme migColorScheme = c25256BtC.A01;
                c39194Iih.A00 = migColorScheme.BCJ();
                AbstractC93744aC.A17(c39194Iih.getContext());
                C39194Iih.A02(c39194Iih, false);
                c39194Iih.A01 = migColorScheme.B7P();
                C39194Iih.A00(c39194Iih, c25256BtC.A04 ? 0 : migColorScheme.B7L());
                i = 20;
                c22464Am42 = new C22464Am4(c39194Iih, i);
                return new C2K7(c22464Am42);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                c39194Iih = (C39194Iih) obj2;
                C24750yX.A0G(c39194Iih, 1);
                c39194Iih.A0A.setOnClickListener(new ViewOnClickListenerC27913DEm(this.A00, 3));
                i = 21;
                c22464Am42 = new C22464Am4(c39194Iih, i);
                return new C2K7(c22464Am42);
            case 49:
                C39194Iih c39194Iih2 = (C39194Iih) obj2;
                C24750yX.A0G(c39194Iih2, 1);
                C25256BtC c25256BtC2 = (C25256BtC) this.A00;
                if (c25256BtC2.A05) {
                    int i2 = c25256BtC2.A00;
                    c39194Iih2.A0W(i2, i2);
                } else {
                    c39194Iih2.A0U();
                }
                c22464Am4 = C29559Duc.A00;
                return new C2K7(c22464Am4);
        }
    }
}
