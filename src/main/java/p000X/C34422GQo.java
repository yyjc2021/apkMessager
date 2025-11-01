package p000X;

import android.content.Intent;
import android.text.TextUtils;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.nativepagereply.savedreplies.model.SavedReplyItem;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import redex.C$StoreFenceHelper;

/* renamed from: X.GQo */
/* loaded from: classes7.dex */
public final class C34422GQo {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public InterfaceC76223ei A03;
    public ArrayList A04;
    public boolean A05;
    public boolean A06;

    public static final C34422GQo A00(Object obj) {
        C34422GQo c34422GQo = new C34422GQo();
        c34422GQo.A01 = ECG.A0E();
        c34422GQo.A02 = ECK.A0N();
        c34422GQo.A05 = false;
        c34422GQo.A06 = false;
        c34422GQo.A03 = new C58990TgN(c34422GQo, 2);
        c34422GQo.A00 = (FbUserSession) obj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c34422GQo;
    }

    public static void A01(FbUserSession fbUserSession, U9Z u9z, C34422GQo c34422GQo, String str, String str2, String str3) {
        MailboxFeature mailboxFeature = (MailboxFeature) C1C7.A04(fbUserSession, 69394);
        Long lA0c = TextUtils.isEmpty(str3) ? null : C18O.A0c(str3);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new Th8(mailboxFeature, lA0c, mailboxFutureImplA04, str, str2, 1), false);
        mailboxFutureImplA04.addResultCallback(new C56232Ryg(c34422GQo, u9z, 22));
    }

    public static void A02(FbUserSession fbUserSession, U9Z u9z, C34422GQo c34422GQo, String str, String str2, String str3, long j) {
        MailboxFeature mailboxFeature = (MailboxFeature) C1C7.A04(fbUserSession, 69394);
        Long lA0c = TextUtils.isEmpty(str3) ? null : C18O.A0c(str3);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new S0K(mailboxFeature, lA0c, mailboxFutureImplA04, str, str2, 0, j), false);
        mailboxFutureImplA04.addResultCallback(new C56232Ryg(c34422GQo, u9z, 23));
    }

    public ArrayList A03() {
        ECS ecsA0e;
        ArrayList arrayListA0t = this.A04;
        if (arrayListA0t == null) {
            arrayListA0t = AnonymousClass001.A0t();
            try {
                MailboxFeature mailboxFeature = (MailboxFeature) C1C7.A04(this.A00, 69394);
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C56232Ryg(mailboxFeature, mailboxFutureImplA04, 6), false);
                ecsA0e = AbstractC22352AkD.A0e(mailboxFutureImplA04.get());
            } catch (InterruptedException | CancellationException | ExecutionException e) {
                C18960nH.A0H("MsysSavedRepliesStorageHandler", "Failed to load msys saved reply data", e);
            }
            if (ecsA0e == null) {
                C18960nH.A0E("MsysSavedRepliesStorageHandler", "Failed to load msys saved reply data due to null cursor");
                return arrayListA0t;
            }
            for (int i = 0; i < C18N.A04(ecsA0e); i++) {
                long jA07 = AbstractC22353AkE.A07(ecsA0e, i, 0);
                String strA0n = AbstractC22357AkI.A0n(ecsA0e, i);
                String strA0o = AbstractC22357AkI.A0o(ecsA0e, i);
                C2N6.A07(strA0o, "message");
                Long nullableLong = ecsA0e.mResultSet.getNullableLong(i, 3);
                Long nullableLong2 = ecsA0e.mResultSet.getNullableLong(i, 4);
                Long nullableLong3 = ecsA0e.mResultSet.getNullableLong(i, 5);
                String string = ecsA0e.mResultSet.getString(i, 10);
                String strA0w = AbstractC22357AkI.A0w(ecsA0e, i);
                String strA0v = AbstractC22357AkI.A0v(ecsA0e, i);
                String strValueOf = String.valueOf(ecsA0e.mResultSet.getNullableLong(i, 6));
                SavedReplyItem savedReplyItem = new SavedReplyItem();
                savedReplyItem.A06 = strValueOf;
                savedReplyItem.A07 = strA0v;
                savedReplyItem.A08 = strA0w;
                savedReplyItem.A01 = nullableLong3;
                savedReplyItem.A09 = null;
                savedReplyItem.A02 = nullableLong2;
                savedReplyItem.A03 = null;
                savedReplyItem.A0A = string;
                C2N6.A07(strA0o, "message");
                savedReplyItem.A0B = strA0o;
                savedReplyItem.A04 = null;
                savedReplyItem.A00 = jA07;
                savedReplyItem.A0C = strA0n;
                savedReplyItem.A05 = nullableLong;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0t.add(savedReplyItem);
            }
            if (this.A05) {
                this.A04 = arrayListA0t;
            }
        }
        return arrayListA0t;
    }

    public void A04() {
        if (this.A05) {
            return;
        }
        this.A05 = true;
        ((C23K) C1C7.A04(this.A00, 66145)).A00(this.A03);
        if (this.A06) {
            this.A04 = null;
            C1OF c1ofA0e = ECF.A0e(this.A01);
            FbUserSession fbUserSession = this.A00;
            Intent intentA03 = AbstractC76803hP.A03();
            intentA03.setAction(AbstractC36434HSp.A00(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS));
            intentA03.putExtra(C18M.A00(7), C1CL.A02(fbUserSession));
            C1OF.A02(intentA03, c1ofA0e);
            this.A06 = false;
        }
    }

    public void A05() {
        if (this.A05) {
            ((C23K) C1C7.A04(this.A00, 66145)).A01(this.A03);
            this.A04 = null;
            this.A05 = false;
            this.A06 = true;
        }
    }

    public void A06(U9Z u9z, long j) {
        C9Sv c9Sv = (C9Sv) C1C7.A04(this.A00, 69394);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c9Sv.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C59118TiV(c9Sv, mailboxFutureImplA04, 4, j), false);
        mailboxFutureImplA04.addResultCallback(new C56232Ryg(this, u9z, 21));
    }

    public void A07(U9Z u9z, MediaResource mediaResource, String str, String str2) {
        if (mediaResource == null) {
            A01(this.A00, u9z, this, str, str2, "");
            return;
        }
        ListenableFuture listenableFutureDCr = ((HRG) C1C7.A04(this.A00, 132652)).DCr(mediaResource);
        C1E6.A0C(this.A02, new C37818Hy0(u9z, this, str, str2, 4), listenableFutureDCr);
    }

    public void A08(U9Z u9z, MediaResource mediaResource, String str, String str2, long j) {
        String strA02;
        if (mediaResource == null) {
            strA02 = "";
        } else {
            strA02 = mediaResource.A02();
            if (strA02 == null) {
                ListenableFuture listenableFutureDCr = ((HRG) C1C7.A04(this.A00, 132652)).DCr(mediaResource);
                C1E6.A0C(this.A02, new EWm(u9z, this, str, str2, j), listenableFutureDCr);
                return;
            }
        }
        A02(this.A00, u9z, this, str, str2, strA02, j);
    }
}
