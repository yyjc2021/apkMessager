package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.EFq */
/* loaded from: classes7.dex */
public final class C30263EFq implements HRG, C4H3 {
    public C30266EFt A00;
    public MailboxCallback A01;
    public Function1 A02;
    public final C273418w A03;
    public final C273418w A04;
    public final InterfaceC50553OYf A05;
    public final InterfaceC50553OYf A06;
    public final InterfaceC12750aj A07;

    public C30263EFq(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        C30262EFp c30262EFp = new C30262EFp(6);
        this.A07 = c30262EFp;
        ((C29561Jx) C273418w.A0D(C273518x.A00(67657))).A00(this);
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 98502);
        this.A03 = ECF.A0Y();
        C31701Wa c31701Wa = new C31701Wa();
        TimeUnit timeUnit = TimeUnit.MINUTES;
        c31701Wa.A05(10L, timeUnit);
        C63272te c63272teA02 = c31701Wa.A02();
        this.A05 = c63272teA02;
        C31701Wa c31701Wa2 = new C31701Wa();
        c31701Wa2.A05(10L, timeUnit);
        C63272te c63272teA022 = c31701Wa2.A02();
        this.A06 = c63272teA022;
        this.A02 = new C22554AnZ(this, 34);
        F7r f7r = (F7r) C273418w.A0D(this.A04);
        C30264EFr c30264EFr = new C30264EFr(c63272teA02, c63272teA022, c30262EFp);
        this.A01 = c30264EFr;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = f7r.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C30265EFs(15, c30264EFr, mailboxFutureImplA04, f7r, new C30266EFt(interfaceExecutorC879147rARm, f7r)), false);
        C4AO c4aoCwv = mailboxFutureImplA04.Cwv(C273418w.A0E(this.A03));
        Function1 function1 = this.A02;
        c4aoCwv.D4A(function1 != null ? new ECr(function1, 43) : null);
    }

    @Override // p000X.HRG
    public void A6L(JQ2 jq2) {
    }

    @Override // p000X.HRG
    public void AEI(MediaResource mediaResource) {
    }

    @Override // p000X.HRG
    public void AEJ(String str) {
    }

    @Override // p000X.C4H3
    public void AG0() {
        C30266EFt c30266EFt = this.A00;
        if (c30266EFt != null) {
            c30266EFt.DGk();
        }
        this.A00 = null;
        this.A01 = null;
        this.A02 = null;
        this.A05.BUX();
        this.A06.BUX();
    }

    @Override // p000X.HRG
    public void ARr(Message message) {
    }

    @Override // p000X.HRG
    public C152397Aw B12(MontageCard montageCard) {
        return null;
    }

    @Override // p000X.HRG
    public double B7l(MediaResource mediaResource) {
        Double d;
        Uri uri;
        Long lValueOf = (mediaResource == null || (uri = mediaResource.A0G) == null) ? null : Long.valueOf(C66I.A00(uri));
        if (lValueOf != null) {
            this.A05.Cju(lValueOf, mediaResource);
            EGF egf = (EGF) this.A06.AsH(lValueOf);
            if (egf != null && (d = egf.A01) != null) {
                return d.doubleValue();
            }
        }
        return 0.0d;
    }

    @Override // p000X.HRG
    public C30333EIp BFW(MediaResource mediaResource) {
        Uri uri;
        Long lValueOf;
        if (mediaResource != null && (uri = mediaResource.A0G) != null && (lValueOf = Long.valueOf(C66I.A00(uri))) != null) {
            this.A05.Cju(lValueOf, mediaResource);
            EGF egf = (EGF) this.A06.AsH(lValueOf);
            if (egf != null) {
                return egf.A00;
            }
        }
        return C30333EIp.A0D;
    }

    @Override // p000X.HRG
    public C152397Aw BMB(Message message) {
        return new C152397Aw(EnumC30327EIj.NOT_ALL_STARTED, C30333EIp.A0D);
    }

    @Override // p000X.HRG
    public boolean Bcc() {
        return false;
    }

    @Override // p000X.HRG
    public void Cou(JQ2 jq2) {
    }

    @Override // p000X.HRG
    public MontageCard CsJ(MontageCard montageCard) {
        return null;
    }

    @Override // p000X.HRG
    public Message CsP(Message message) {
        return null;
    }

    @Override // p000X.HRG
    public void D5P(Capabilities capabilities) {
    }

    @Override // p000X.HRG
    public ListenableFuture DCr(MediaResource mediaResource) {
        ListenableFuture listenableFuture = C1FJ.A01;
        C24750yX.A0C(listenableFuture);
        return listenableFuture;
    }

    @Override // p000X.HRG
    public ListenableFuture DCs(MediaResource mediaResource, boolean z) {
        ListenableFuture listenableFuture = C1FJ.A01;
        C24750yX.A0C(listenableFuture);
        return listenableFuture;
    }
}
