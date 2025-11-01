package p000X;

import android.content.Context;
import android.view.ViewOutlineProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.montage.model.MontageBucketInfo;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.user.model.UserKey;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* renamed from: X.6dI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C138006dI extends C1H4 {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final MontageBucketInfo A03;
    public final InterfaceC22000Adx A04;
    public final C136506ad A05;
    public final AbstractC90674Kz A06;
    public final C29X A07;
    public final MigColorScheme A08;
    public final InterfaceC78183kB A09;
    public final String A0A;
    public final boolean A0B;
    public final boolean A0C;

    public C138006dI(FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, C29X c29x, MontageBucketInfo montageBucketInfo, InterfaceC22000Adx interfaceC22000Adx, C136506ad c136506ad, MigColorScheme migColorScheme, InterfaceC78183kB interfaceC78183kB, String str, boolean z, boolean z2) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A09 = interfaceC78183kB;
        this.A08 = migColorScheme;
        this.A03 = montageBucketInfo;
        this.A04 = interfaceC22000Adx;
        this.A05 = c136506ad;
        this.A0B = z;
        this.A0C = z2;
        this.A06 = abstractC90674Kz;
        this.A07 = c29x;
        this.A0A = str;
        this.A01 = C273518x.A00(16691);
        this.A02 = C273518x.A00(115155);
    }

    /* JADX WARN: Code restructure failed: missing block: B:95:0x0297, code lost:
    
        if (r12.A01(r1) != false) goto L74;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x029a  */
    /* JADX WARN: Type inference failed for: r0v105, types: [X.6dP] */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        int iBBA;
        UserKey userKey;
        String str;
        MontageCard montageCard;
        MontageUser montageUser;
        int i;
        C49332Fj c49332Fj;
        Function1 c22439Ald;
        int i2;
        String strA08;
        ParticipantInfo participantInfo;
        String str2;
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        C6GH c6gh = (C6GH) C28231Dh.A01(context, 68048);
        AbstractC90674Kz abstractC90674Kz = this.A06;
        C138046dM c138046dM = abstractC90674Kz != null ? new C138046dM((C138026dK) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_titlebar_profileimage_TitleBarProfileImageInterfaceSpec", "All", new Object[]{this.A00, abstractC90674Kz, context})) : null;
        C2JG c2jgA00 = C2JB.A00(c479229a, new C186688qS(46, c138046dM, this));
        C2JG c2jgA002 = C2JB.A00(c479229a, new C186638qM(c138046dM, 16));
        final C2JG c2jgA003 = C2JB.A00(c479229a, C138066dO.A00);
        if (abstractC90674Kz != null) {
            ((C138056dN) ((C186358pr) c2jgA00.A00()).A01).A00 = new Object() { // from class: X.6dP
            };
        }
        C2JI.A00(c479229a, new C186688qS(45, c2jgA00, c2jgA002), new Object[]{new Object()});
        FbUserSession fbUserSession = this.A00;
        C57772iK c57772iK = (C57772iK) AbstractC29061Hl.A06(fbUserSession, 99682);
        MontageBucketInfo montageBucketInfo = this.A03;
        MigColorScheme migColorScheme = this.A08;
        String str3 = this.A0A;
        C24750yX.A0G(fbUserSession, 0);
        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341693239664110L)) {
            if (!ConstantsKt.CAMERA_ID_BACK.equals(str3)) {
                if ("2".equals(str3)) {
                }
            }
        } else {
            if (montageBucketInfo != null) {
                boolean z = montageBucketInfo.A05;
                ImmutableList immutableList = montageBucketInfo.A02;
                if (z) {
                    C24750yX.A0C(immutableList);
                    long jNow = ((InterfaceC17960lN) c6gh.A01.A00.get()).now();
                    if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
                        Iterator<E> it = immutableList.iterator();
                        while (it.hasNext()) {
                            MontageCard montageCard2 = (MontageCard) it.next();
                            long j = montageCard2.A05;
                            Long l = montageCard2.A0F;
                            if (j + (l != null ? l.longValue() : 0L) > jNow) {
                                montageCard = (MontageCard) immutableList.get(0);
                                if (montageCard != null || (montageUser = montageCard.A08) == null) {
                                    userKey = null;
                                } else {
                                    userKey = montageUser.A01;
                                    if (userKey != null) {
                                    }
                                }
                                MontageBucketPreview montageBucketPreview = (MontageBucketPreview) ((C51442Pk) AbstractC29061Hl.A06(fbUserSession, 65743)).A03((userKey != null || (str = userKey.f3830id) == null) ? -1L : Long.parseLong(str)).orNull();
                                iBBA = (montageBucketPreview == null && montageBucketPreview.A0B) ? migColorScheme.BBA() : migColorScheme.BB9();
                            }
                        }
                    }
                } else {
                    ImmutableList immutableListA01 = AbstractC30354EJm.A01(immutableList);
                    C24750yX.A0C(immutableListA01);
                    if (c6gh.A0J(immutableListA01)) {
                        if (immutableList != null) {
                            montageCard = (MontageCard) immutableList.get(0);
                            if (montageCard != null) {
                                userKey = null;
                                if (userKey != null) {
                                    MontageBucketPreview montageBucketPreview2 = (MontageBucketPreview) ((C51442Pk) AbstractC29061Hl.A06(fbUserSession, 65743)).A03((userKey != null || (str = userKey.f3830id) == null) ? -1L : Long.parseLong(str)).orNull();
                                    if (montageBucketPreview2 == null) {
                                    }
                                }
                            }
                        }
                    }
                }
            }
            iBBA = 0;
        }
        boolean z2 = this.A0B;
        C136506ad c136506ad = this.A05;
        InterfaceC22000Adx interfaceC22000Adx = this.A04;
        if (z2 && c136506ad != null) {
            i = 3;
        } else if (montageBucketInfo == null || interfaceC22000Adx == null) {
            i = 1;
        } else {
            i = 2;
            if (iBBA == 0) {
            }
        }
        C53332Zj c53332ZjA05 = C53322Zi.A05(c41681s6);
        c53332ZjA05.A2P(fbUserSession);
        c53332ZjA05.A2Q(AbstractC53282Ze.A06);
        c53332ZjA05.A2S(this.A09);
        C53322Zi c53322Zi = c53332ZjA05.A01;
        c53322Zi.A00 = iBBA;
        c53332ZjA05.A2R(migColorScheme);
        c53332ZjA05.A1l(new C49332Fj(new C187848sg(c479229a, this, i)));
        if (i == 2) {
            c22439Ald = new C186668qQ(35, c479229a, this);
        } else if (i == 3) {
            c22439Ald = new C22439Ald(this, 36);
        } else {
            c49332Fj = null;
            c53322Zi.A03 = c49332Fj;
            if (i != 2) {
                if (montageBucketInfo != null) {
                    ImmutableList immutableList2 = montageBucketInfo.A02;
                    if (!immutableList2.isEmpty()) {
                        if (montageBucketInfo.A05) {
                            MontageUser montageUser2 = ((MontageCard) immutableList2.get(0)).A08;
                            if (montageUser2 != null) {
                                str2 = montageUser2.A02;
                                if (str2 != null) {
                                    strA08 = AbstractC480029j.A09(c479229a, str2, c6gh.A0H(montageBucketInfo) ? 2132027594 : 2132027593);
                                }
                            }
                        } else {
                            Message messageA08 = c6gh.A08(AbstractC30354EJm.A01(immutableList2));
                            if (messageA08 != null && (participantInfo = messageA08.A0L) != null) {
                                str2 = participantInfo.A0A.A00;
                                if (str2 != null) {
                                }
                            }
                        }
                        c53332ZjA05.A2L(strA08);
                        c53332ZjA05.A28("android.widget.Button");
                        c53322Zi.A02 = (C45441zC) ((C186358pr) c2jgA00.A00()).A00;
                        c53332ZjA05.A1Z((C45441zC) ((C186358pr) c2jgA00.A00()).A06);
                        c53332ZjA05.A1Y((C45441zC) ((C186358pr) c2jgA00.A00()).A05);
                        c53332ZjA05.A1X((C45441zC) ((C186358pr) c2jgA00.A00()).A02);
                        Object obj = ((C186358pr) c2jgA00.A00()).A03;
                        AbstractC63432tz abstractC63432tz = ((AbstractC88894Cm) c53332ZjA05).A00;
                        abstractC63432tz.A0I().put(6, obj);
                        abstractC63432tz.A0I().put(7, ((C186358pr) c2jgA00.A00()).A04);
                        c53332ZjA05.A1T((ViewOutlineProvider) c2jgA003.A00());
                        c53332ZjA05.A2F(false);
                        if (!this.A0C) {
                            AbstractC49322Fi.A00(c53332ZjA05, this.A07);
                            return c53332ZjA05.A2N();
                        }
                        C29X c29x = this.A07;
                        if (c29x == null) {
                            c29x = C29X.A02;
                        }
                        C1287564u c1287564u = new C1287564u(c41681s6);
                        AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
                        c1287564u.A07(anonymousClass277, 0.5f);
                        c1287564u.A08(anonymousClass277, migColorScheme.Aw9());
                        c1287564u.A02(18.0f);
                        C61692qy c61692qy = new C61692qy(C0RG.A01, c1287564u.A01(), 1);
                        if (c29x == C29X.A02) {
                            c29x = null;
                        }
                        C29X c29x2 = new C29X(c29x, c61692qy);
                        C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
                        c2h4.A00(c53332ZjA05.A2N());
                        return C2H5.A0g(c41681s6, c2h4, c29x2, null, null, null, null, null, false);
                    }
                }
                i2 = 2132027592;
            } else {
                i2 = 2132034149;
                if (i == 3) {
                    i2 = 2132034514;
                }
            }
            strA08 = AbstractC480029j.A08(c479229a, i2);
            c53332ZjA05.A2L(strA08);
            c53332ZjA05.A28("android.widget.Button");
            c53322Zi.A02 = (C45441zC) ((C186358pr) c2jgA00.A00()).A00;
            c53332ZjA05.A1Z((C45441zC) ((C186358pr) c2jgA00.A00()).A06);
            c53332ZjA05.A1Y((C45441zC) ((C186358pr) c2jgA00.A00()).A05);
            c53332ZjA05.A1X((C45441zC) ((C186358pr) c2jgA00.A00()).A02);
            Object obj2 = ((C186358pr) c2jgA00.A00()).A03;
            AbstractC63432tz abstractC63432tz2 = ((AbstractC88894Cm) c53332ZjA05).A00;
            abstractC63432tz2.A0I().put(6, obj2);
            abstractC63432tz2.A0I().put(7, ((C186358pr) c2jgA00.A00()).A04);
            c53332ZjA05.A1T((ViewOutlineProvider) c2jgA003.A00());
            c53332ZjA05.A2F(false);
            if (!this.A0C) {
            }
        }
        c49332Fj = new C49332Fj(c22439Ald);
        c53322Zi.A03 = c49332Fj;
        if (i != 2) {
        }
        strA08 = AbstractC480029j.A08(c479229a, i2);
        c53332ZjA05.A2L(strA08);
        c53332ZjA05.A28("android.widget.Button");
        c53322Zi.A02 = (C45441zC) ((C186358pr) c2jgA00.A00()).A00;
        c53332ZjA05.A1Z((C45441zC) ((C186358pr) c2jgA00.A00()).A06);
        c53332ZjA05.A1Y((C45441zC) ((C186358pr) c2jgA00.A00()).A05);
        c53332ZjA05.A1X((C45441zC) ((C186358pr) c2jgA00.A00()).A02);
        Object obj22 = ((C186358pr) c2jgA00.A00()).A03;
        AbstractC63432tz abstractC63432tz22 = ((AbstractC88894Cm) c53332ZjA05).A00;
        abstractC63432tz22.A0I().put(6, obj22);
        abstractC63432tz22.A0I().put(7, ((C186358pr) c2jgA00.A00()).A04);
        c53332ZjA05.A1T((ViewOutlineProvider) c2jgA003.A00());
        c53332ZjA05.A2F(false);
        if (!this.A0C) {
        }
    }
}
