package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbavatar.config.AvatarConfigRepository;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mci.LoggingOption;
import com.facebook.quicklog.EventBuilder;
import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.List;

/* renamed from: X.6w7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C148506w7 implements InterfaceC164347m0 {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C113775Vj A0D;
    public final C148436w0 A0E;
    public final HeterogeneousMap A0F;
    public final InterfaceC22046Aei A0G;
    public final List A0H;
    public final boolean A0I;
    public final boolean A0J;

    public C148506w7(Context context, FbUserSession fbUserSession, C113775Vj c113775Vj, HeterogeneousMap heterogeneousMap, InterfaceC22046Aei interfaceC22046Aei, List list, boolean z, boolean z2) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(heterogeneousMap, 2);
        C24750yX.A0G(fbUserSession, 3);
        C24750yX.A0G(c113775Vj, 4);
        C24750yX.A0G(list, 7);
        C24750yX.A0G(interfaceC22046Aei, 8);
        this.A00 = context;
        this.A0F = heterogeneousMap;
        this.A01 = fbUserSession;
        this.A0D = c113775Vj;
        this.A0J = z;
        this.A0I = z2;
        this.A0H = list;
        this.A0G = interfaceC22046Aei;
        this.A03 = C273318u.A01(context, 99412);
        this.A06 = AbstractC29061Hl.A00(context, fbUserSession, 65701);
        this.A0C = C273518x.A00(32774);
        this.A09 = C273318u.A00(83241);
        this.A0B = C273318u.A01(context, 100899);
        this.A04 = C273318u.A01(context, 68588);
        this.A08 = C273518x.A00(68564);
        this.A0A = C273318u.A01(context, 69014);
        this.A05 = C273318u.A01(context, 68563);
        this.A07 = C273318u.A01(context, 98413);
        this.A0E = new C148436w0(list);
        this.A02 = C273318u.A00(148194);
    }

    public static final LoggingOption A00(ThreadKey threadKey, C51R c51r, C148506w7 c148506w7, InterfaceC164647mX interfaceC164647mX, Long l, String str, String str2) {
        C273418w.A0G(c148506w7.A05);
        return C112735Qb.A01(c51r != null ? Integer.valueOf(c51r.f380id) : null, Integer.valueOf(c148506w7.A0D.A00(threadKey, false)), l, ((AbstractC187088rA) interfaceC164647mX).A09, str2, str);
    }

    public static String A01(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "avatar_revision_id";
            case 1:
                return "style_id";
            default:
                return "avatar_id";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(C5RU c5ru, Sticker sticker, C148506w7 c148506w7, boolean z) {
        int i;
        Integer num;
        if (c5ru.A00 == 1 && sticker != null && sticker.A01()) {
            QGQ qgq = (QGQ) C273418w.A0D(c148506w7.A02);
            C141366jS c141366jS = ((AvatarConfigRepository) C1C7.A02(c148506w7.A00, c148506w7.A01, 67685)).A00;
            EventBuilder eventBuilderAnnotate = C273418w.A0C(qgq.A00).markEventBuilder(744817868, null).annotate(A01(C0RG.A00), c141366jS != null ? c141366jS.A02 : 0L);
            String strA01 = A01(C0RG.A01);
            if (c141366jS == null || (num = c141366jS.A03) == null) {
                i = 0;
            } else {
                int iIntValue = num.intValue();
                i = 1;
                if (iIntValue != 0) {
                    i = 2;
                    if (iIntValue != 1) {
                    }
                }
            }
            EventBuilder eventBuilderAnnotate2 = eventBuilderAnnotate.annotate(strA01, i);
            if (!z) {
                eventBuilderAnnotate2.annotate(A01(C0RG.A0C), c141366jS != null ? c141366jS.A01 : 0L);
            }
            eventBuilderAnnotate2.report();
        }
    }

    @Override // p000X.InterfaceC164347m0
    public String Azg() {
        return "SdkStickerMessageSendBinder";
    }

    @Override // p000X.InterfaceC164347m0
    public boolean BVN(InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 0);
        return interfaceC164647mX instanceof C113935Wc;
    }

    @Override // p000X.InterfaceC164347m0
    public void CvH(FbUserSession fbUserSession, ThreadKey threadKey, C51R c51r, InterfaceC164647mX interfaceC164647mX, String str, String str2, boolean z) {
        long jA00;
        Long lA0g;
        long jA002;
        Long lA0g2;
        boolean zA0V = C24750yX.A0V(threadKey, interfaceC164647mX);
        C24750yX.A0G(fbUserSession, 3);
        C113935Wc c113935Wc = interfaceC164647mX instanceof C113935Wc ? (C113935Wc) interfaceC164647mX : null;
        if (c113935Wc == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (threadKey.A19()) {
            Sticker sticker = c113935Wc.A00;
            if (sticker == null) {
                throw AnonymousClass001.A0L("Required value was null.");
            }
            C273418w.A0G(this.A0A);
            C112155Ng c112155Ng = new C112155Ng(threadKey);
            String str3 = c113935Wc.A0A;
            if (str3 == null || (lA0g2 = AbstractC18180ln.A0g(str3)) == null) {
                C273418w.A0G(this.A0C);
                jA002 = AbstractC09130Jc.A00();
            } else {
                jA002 = lA0g2.longValue();
            }
            AbstractC42681u7.A02(null, null, new C36186HIh(c113935Wc, this, sticker, c112155Ng, c51r, threadKey, str, str2, null, zA0V ? 1 : 0, jA002), AbstractC93754aD.A10(), 3);
            return;
        }
        if (!threadKey.A1T() && !threadKey.A1V() && !threadKey.A16() && !threadKey.A17() && !threadKey.A1I()) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Sticker send for ");
            sbA0k.append(threadKey.A06);
            throw AnonymousClass001.A0Q(" not supported", sbA0k);
        }
        String str4 = c113935Wc.A09;
        if (str4 != null) {
            this.A0D.A02(this.A00, threadKey, null, str4, C5x9.A03(c113935Wc.A03));
        }
        String str5 = c113935Wc.A0A;
        if (str5 == null || (lA0g = AbstractC18180ln.A0g(str5)) == null) {
            C273418w.A0G(this.A0C);
            jA00 = AbstractC09130Jc.A00();
        } else {
            jA00 = lA0g.longValue();
        }
        C877146l c877146l = (C877146l) C273418w.A0D(this.A06);
        String strA00 = C112785Qg.A00(this.A08, threadKey);
        Number numberA0c = C18O.A0c(c113935Wc.A03);
        C159607e5 c159607e5 = C159607e5.A00;
        C9IR c9ir = (C9IR) c113935Wc.B09(c159607e5);
        String str6 = c9ir != null ? c9ir.A01 : null;
        C9IR c9ir2 = (C9IR) c113935Wc.B09(c159607e5);
        c877146l.A0O(A00(threadKey, c51r, this, c113935Wc, Long.valueOf(jA00), str, str2), null, C81I.A00.A00(c113935Wc), numberA0c, c9ir2 != null ? Integer.valueOf(c9ir2.A00) : null, null, null, strA00, null, str6, ((C5W4) C273418w.A0D(this.A07)).A00(fbUserSession, threadKey, this.A0F, c113935Wc, null, this.A0H)).A01.addResultCallback(new C22414AlE(c113935Wc, this, 6));
    }
}
