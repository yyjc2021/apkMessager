package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.facebook.xapp.messaging.contentsearch.messengerexternalmedia.model.MessengerExternalMediaResource;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.List;
import java.util.Locale;

/* renamed from: X.71Q, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C71Q implements InterfaceC30112E8y {
    public C4AO A00;
    public C4AO A01;
    public C4AO A02;
    public InterfaceC76223ei A03;
    public final Context A04;
    public final C273418w A06;
    public final FbUserSession A08;
    public final C273418w A05 = C273518x.A00(148138);
    public final C273418w A07 = C273518x.A00(16436);

    public C71Q(FbUserSession fbUserSession, Context context) {
        this.A04 = context;
        this.A08 = fbUserSession;
        this.A06 = AbstractC29061Hl.A00(context, fbUserSession, 99124);
    }

    public static final void A00(FbUserSession fbUserSession, C71Q c71q) {
        InterfaceC76223ei interfaceC76223ei = c71q.A03;
        if (interfaceC76223ei != null) {
            AbstractC45281yp.A01(interfaceC76223ei, (C4GJ) AbstractC29061Hl.A04(c71q.A04, fbUserSession, 16585));
            c71q.A03 = null;
        }
    }

    public static final void A01(FbUserSession fbUserSession, C71Q c71q, SettableFuture settableFuture, String str) {
        A00(fbUserSession, c71q);
        C46255Lv7 c46255Lv7 = new C46255Lv7(fbUserSession, c71q, settableFuture, str);
        c71q.A03 = c46255Lv7;
        AbstractC45281yp.A00(c46255Lv7, (C4GJ) AbstractC29061Hl.A04(c71q.A04, fbUserSession, 16585));
    }

    public static final void A02(FbUserSession fbUserSession, C71Q c71q, SettableFuture settableFuture, String str) {
        MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A04(c71q.A04, fbUserSession, 99765);
        C49634Nru c49634Nru = new C49634Nru(c71q, settableFuture, 0);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c49634Nru);
        C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rA0P, new C49638Nry(mailboxFeature, mailboxFutureImplA06, str, 0), false);
        c71q.A01 = mailboxFutureImplA06;
    }

    public static final void A03(FbUserSession fbUserSession, C71Q c71q, SettableFuture settableFuture, String str, String str2) {
        MailboxFeature mailboxFeature = (MailboxFeature) C273418w.A0D(c71q.A06);
        Ns4 ns4 = new Ns4(fbUserSession, c71q, settableFuture, str2, 1);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, ns4);
        C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rARm, new C30256EFj(mailboxFeature, mailboxFutureImplA06, str, str2, 2), false);
        c71q.A00 = mailboxFutureImplA06;
    }

    public final C27201CqW A04(LvT lvT) {
        ImmutableList immutableListM410of;
        Uri uriA04;
        Uri uriA042;
        if (lvT == null || C18N.A04(lvT) <= 0) {
            immutableListM410of = ImmutableList.m410of();
        } else {
            ImmutableList.Builder builderBuilderWithExpectedSize = ImmutableList.builderWithExpectedSize(C18N.A04(lvT));
            int iA04 = C18N.A04(lvT);
            for (int i = 0; i < iA04; i++) {
                try {
                    uriA04 = C0C4.A04(lvT.mResultSet.getString(i, 5));
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                if (uriA04 == null) {
                    uriA04 = Uri.EMPTY;
                }
                String strValueOf = String.valueOf(lvT.mResultSet.getLong(i, 2));
                String string = lvT.mResultSet.getString(i, 6);
                long jIntValue = lvT.mResultSet.getNullableInteger(i, 11) != null ? r0.intValue() : 0L;
                C24750yX.A0F(string);
                C5VO c5vo = C24750yX.A0W("video", 1, AbstractC93754aD.A0u(Locale.US, string)) ? C5VO.A0I : C5VO.A0G;
                try {
                    uriA042 = C0C4.A04(lvT.mResultSet.getString(i, 4));
                } catch (SecurityException | UnsupportedOperationException unused2) {
                }
                if (uriA042 == null) {
                    uriA042 = Uri.EMPTY;
                }
                C5VS c5vsA00 = C5VS.A00();
                C24750yX.A0F(uriA04);
                c5vsA00.A03(uriA04);
                c5vsA00.A0D = uriA04;
                c5vsA00.A0F = uriA04;
                c5vsA00.A1A = true;
                c5vsA00.A00 = lvT.mResultSet.getInteger(i, 8);
                c5vsA00.A04 = lvT.mResultSet.getInteger(i, 7);
                c5vsA00.A0R = c5vo;
                c5vsA00.A0x = string;
                c5vsA00.A08 = jIntValue;
                c5vsA00.A0Z = new MediaResourceSendSource(C5VY.A05, C5VZ.A07);
                GBV gbv = new GBV();
                gbv.A04 = strValueOf;
                gbv.A06 = "Tenor";
                c5vsA00.A0J = new ContentAppAttribution(gbv);
                c5vsA00.A0h = lvT.mResultSet.getString(i, 10);
                MediaResource mediaResourceA0p = AbstractC93734aB.A0p(c5vsA00);
                ImmutableList.m410of();
                ImmutableList immutableListM411of = ImmutableList.m411of((Object) mediaResourceA0p);
                C2N6.A07(immutableListM411of, "mediaItems");
                C2N6.A07(strValueOf, "appId");
                String string2 = lvT.mResultSet.getString(i, 3);
                C2N6.A07(string2, "resultId");
                C5VS c5vsA01 = C5VS.A01(mediaResourceA0p);
                C24750yX.A0F(uriA042);
                c5vsA01.A03(uriA042);
                c5vsA01.A0D = uriA042;
                c5vsA01.A0F = uriA042;
                c5vsA01.A07(C5VO.A03);
                c5vsA01.A0x = (C18N.A1X(C273418w.A09(this.A05), 36322937854447143L) ? EnumC118355hZ.A04 : EnumC118355hZ.A02).value;
                builderBuilderWithExpectedSize.add((Object) new MessengerExternalMediaResource(uriA04, AbstractC93734aB.A0p(c5vsA01), immutableListM411of, strValueOf, "Tenor", string2));
            }
            immutableListM410of = builderBuilderWithExpectedSize.build();
        }
        C24750yX.A0C(immutableListM410of);
        return new C27201CqW(immutableListM410of, null);
    }

    @Override // p000X.InterfaceC30112E8y
    /* renamed from: A05, reason: merged with bridge method [inline-methods] */
    public SettableFuture DCL(String str) {
        String str2 = str;
        C4AO c4ao = this.A00;
        if (c4ao != null) {
            c4ao.cancel();
        }
        this.A00 = null;
        C4AO c4ao2 = this.A01;
        if (c4ao2 != null) {
            c4ao2.cancel();
        }
        this.A01 = null;
        C4AO c4ao3 = this.A02;
        if (c4ao3 != null) {
            c4ao3.cancel();
        }
        this.A02 = null;
        if (str == null) {
            str2 = "";
        }
        SettableFuture settableFutureA0f = C18N.A0f();
        FbUserSession fbUserSession = this.A08;
        C0M4 c0m4 = this.A05.A00;
        c0m4.get();
        List listA1H = AbstractC16250gj.A1H(Integer.valueOf(C18N.A1X(C1CO.A08(), 36322937854447143L) ? 4 : 2), Integer.valueOf(C18N.A1V(C1DO.A09, C1CO.A09(c0m4), 36322937854316069L) ? 6 : 7));
        MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A04(this.A04, fbUserSession, 99765);
        NsF nsF = new NsF(fbUserSession, mailboxFeature, this, settableFutureA0f, str2, 0);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, nsF);
        if (!interfaceExecutorC879147rA0P.CtE(new Ns4(mailboxFeature, listA1H, mailboxFutureImplA06, str2, 0))) {
            mailboxFutureImplA06.cancel(false);
        }
        return settableFutureA0f;
    }
}
