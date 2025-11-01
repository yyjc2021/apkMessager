package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.threadview.model.botresponse.BotResponseMetadata;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.8V0 */
/* loaded from: classes5.dex */
public final class C8V0 implements InterfaceC22171Agz {
    public final C273418w A01 = C273318u.A00(69308);
    public final C273418w A00 = C273518x.A00(67779);

    @NeverInline
    public static final C2J8 A00(C8V0 c8v0) {
        return (C2J8) C273418w.A0D(c8v0.A01);
    }

    public static final void A01(Context context, C0X0 c0x0, InterfaceC141096ir interfaceC141096ir, C181488gO c181488gO, boolean z) {
        BSV bsv;
        BotResponseMetadata botResponseMetadata;
        if (z) {
            Message message = c181488gO.A03;
            Long lA00 = AbstractC182408iA.A00(message);
            if (lA00 == null) {
                return;
            }
            long jLongValue = lA00.longValue();
            List list = c181488gO.A0R;
            C24750yX.A0B(list);
            ImageAttachmentData imageAttachmentData = (ImageAttachmentData) AbstractC12100Xa.A0V(list);
            if (imageAttachmentData == null) {
                return;
            } else {
                bsv = new BSV((Integer) null, (Integer) null, String.valueOf(jLongValue), C24750yX.A03(imageAttachmentData.A06.A02), (message == null || (botResponseMetadata = message.A0o) == null) ? null : botResponseMetadata.A0G, 112, AbstractC182408iA.A04(message));
            }
        } else {
            bsv = null;
        }
        C22367AkT c22367AkTA0G = C18O.A0G();
        if (c22367AkTA0G != null) {
            CKZ ckz = CKZ.A0J;
            String strA0e = C18O.A0e();
            ThreadSummary threadSummary = c181488gO.A05;
            c22367AkTA0G.A0A(context, c0x0, bsv, threadSummary != null ? threadSummary.A0i : null, ckz, null, strA0e, new C29962E3d(interfaceC141096ir, 40), true, z);
        }
    }

    @Override // p000X.InterfaceC22171Agz
    public C1GB ALE(C0X0 c0x0, FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, InterfaceC141096ir interfaceC141096ir, C181488gO c181488gO) {
        MigColorScheme migColorSchemeA0m;
        String strA0P;
        boolean z;
        S2B s2b;
        L8D l8d;
        C29T c29t;
        C29V c29v;
        MigColorScheme migColorSchemeA0m2;
        String strA0P2;
        boolean z2;
        S2B c21248AEd;
        Function0 c22392Aks;
        int i;
        MigColorScheme migColorSchemeA0m3;
        String strA0P3;
        boolean z3;
        DSD dsd;
        int i2;
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0J(1, fbUserSession, c181488gO, interfaceC187048r6, c0x0);
        C8YU c8yu = c181488gO.A04;
        if (!c8yu.A02("ai_bot_try_memu_nux_eligibility")) {
            if (c8yu.A02("ai_bot_try_imagine_create_nux_eligibility")) {
                migColorSchemeA0m3 = AbstractC93734aB.A0m(interfaceC187048r6);
                strA0P3 = c41681s6.A0P(2132018230);
                z3 = c181488gO.A0a;
                dsd = new DSD(0, fbUserSession, c0x0, this, interfaceC141096ir, c41681s6, c181488gO);
                i2 = 39;
            } else if (c8yu.A02("ai_bot_edit_with_ai_eligibility")) {
                migColorSchemeA0m3 = AbstractC93734aB.A0m(interfaceC187048r6);
                strA0P3 = c41681s6.A0P(2132021948);
                z3 = c181488gO.A0a;
                dsd = new DSD(1, fbUserSession, c0x0, this, interfaceC141096ir, c41681s6, c181488gO);
                i2 = 40;
            } else {
                if (!c8yu.A02("ai_bot_memu_retake_photos_nux_eligibility")) {
                    if (c8yu.A02("ai_bot_try_invocation_nux_eligibility")) {
                        migColorSchemeA0m2 = AbstractC93734aB.A0m(interfaceC187048r6);
                        strA0P2 = c41681s6.A0P(2132018231);
                        z2 = c181488gO.A0a;
                        c21248AEd = new C187618sE(0, interfaceC141096ir, this, c41681s6);
                        c22392Aks = new C29676DwV(38, this, fbUserSession);
                    } else {
                        if (!c8yu.A02("ai_bot_animate_this_nux_eligibility")) {
                            if (c8yu.A02("meta_ai_long_press_reply_mustache_nux_eligibility")) {
                                migColorSchemeA0m = AbstractC93734aB.A0m(interfaceC187048r6);
                                strA0P = c41681s6.A0P(2132026587);
                                z = c181488gO.A0a;
                                s2b = C21246AEb.A00;
                                l8d = new L8D(43, fbUserSession, c181488gO, this);
                                c29t = C29T.A05;
                                c29v = C29V.A0B;
                            } else {
                                if (!c8yu.A02("meta_ai_lookup_mustache_nux_eligibility")) {
                                    return new C479929i();
                                }
                                migColorSchemeA0m = AbstractC93734aB.A0m(interfaceC187048r6);
                                strA0P = c41681s6.A0P(AbstractC27703D0n.A00(c181488gO.A03.A0t));
                                z = c181488gO.A0a;
                                s2b = C21247AEc.A00;
                                l8d = new L8D(44, fbUserSession, c181488gO, this);
                                c29t = C29T.A05;
                                c29v = C29V.A07;
                            }
                            return new C25071Bq0(fbUserSession, c29v, c29t, s2b, migColorSchemeA0m, strA0P, l8d, z);
                        }
                        migColorSchemeA0m2 = AbstractC93734aB.A0m(interfaceC187048r6);
                        strA0P2 = c41681s6.A0P(2132018166);
                        z2 = c181488gO.A0a;
                        c21248AEd = new C21248AEd(c41681s6, this, interfaceC141096ir, c181488gO, 0);
                        c22392Aks = new C22392Aks(this, 0);
                    }
                    return new C25071Bq0(fbUserSession, C29V.A07, C29T.A05, c21248AEd, migColorSchemeA0m2, strA0P2, c22392Aks, z2);
                }
                migColorSchemeA0m2 = AbstractC93734aB.A0m(interfaceC187048r6);
                strA0P2 = c41681s6.A0P(2132025618);
                z2 = c181488gO.A0a;
                c21248AEd = new C21248AEd(2, c41681s6, c181488gO, fbUserSession, this);
                i = 46;
            }
            C29676DwV c29676DwV = new C29676DwV(i2, this, c181488gO);
            return new C25071Bq0(fbUserSession, C29V.A07, C29T.A05, dsd, migColorSchemeA0m3, strA0P3, c29676DwV, z3);
        }
        migColorSchemeA0m2 = AbstractC93734aB.A0m(interfaceC187048r6);
        strA0P2 = c41681s6.A0P(2132018232);
        z2 = c181488gO.A0a;
        c21248AEd = new C21248AEd(c41681s6, this, interfaceC141096ir, c181488gO, 1);
        i = 45;
        c22392Aks = new L8D(i, fbUserSession, c181488gO, this);
        return new C25071Bq0(fbUserSession, C29V.A07, C29T.A05, c21248AEd, migColorSchemeA0m2, strA0P2, c22392Aks, z2);
    }

    @Override // p000X.InterfaceC22171Agz
    public void BgH(FbUserSession fbUserSession, C181488gO c181488gO) {
    }

    @Override // p000X.InterfaceC22171Agz
    public boolean D8m(FbUserSession fbUserSession, C181488gO c181488gO) {
        C24750yX.A0G(c181488gO, 1);
        C8YU c8yu = c181488gO.A04;
        return c8yu.A02("ai_bot_try_invocation_nux_eligibility") || c8yu.A02("ai_bot_animate_this_nux_eligibility") || c8yu.A02("ai_bot_try_memu_nux_eligibility") || c8yu.A02("ai_bot_try_imagine_create_nux_eligibility") || c8yu.A02("ai_bot_edit_with_ai_eligibility") || c8yu.A02("ai_bot_memu_retake_photos_nux_eligibility") || c8yu.A02("meta_ai_long_press_reply_mustache_nux_eligibility") || c8yu.A02("meta_ai_lookup_mustache_nux_eligibility");
    }
}
