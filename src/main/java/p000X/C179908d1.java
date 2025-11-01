package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: X.8d1 */
/* loaded from: classes5.dex */
public final class C179908d1 implements HRG {
    public static final String A0F = C179908d1.class.getName();
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C8s6 A04;
    public final C8s6 A05;
    public final C8s6 A06;
    public final C8s6 A07;
    public final C8s6 A08;
    public final InterfaceC50553OYf A09;
    public final C0K4 A0A;
    public final C0K4 A0B;
    public final C0K4 A0C;
    public final C0K4 A0D;
    public final C0K4 A0E;

    public C179908d1(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        Integer num = C0RG.A0C;
        this.A0B = AnonymousClass016.A00(num, C179918d2.A00);
        C31701Wa c31701Wa = new C31701Wa();
        c31701Wa.A05(300L, TimeUnit.SECONDS);
        this.A09 = c31701Wa.A02();
        this.A0D = AnonymousClass016.A00(num, new C186648qN(this, 2));
        this.A0C = AnonymousClass016.A00(num, new C186648qN(this, 1));
        this.A0E = AnonymousClass016.A00(num, new C186648qN(this, 3));
        this.A0A = AnonymousClass016.A00(num, new C186648qN(this, 0));
        this.A03 = C273318u.A00(132622);
        this.A02 = C273518x.A00(164292);
        this.A01 = C273318u.A00(65947);
        this.A04 = new C8s6(this, 0);
        this.A07 = new C8s6(this, 3);
        this.A08 = new C8s6(this, 4);
        this.A06 = new C8s6(this, 2);
        this.A05 = new C8s6(this, 1);
        ((C4GJ) ((C0M4) this.A0C.getValue()).get()).A09(new C187358rd(this, 7));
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

    @Override // p000X.HRG
    public void ARr(Message message) {
    }

    @Override // p000X.HRG
    public C152397Aw B12(MontageCard montageCard) {
        return null;
    }

    @Override // p000X.HRG
    public double B7l(MediaResource mediaResource) {
        Number number;
        C273418w.A0G(this.A03);
        InterfaceC50553OYf interfaceC50553OYf = this.A09;
        if (mediaResource == null || (number = (Number) interfaceC50553OYf.AsH(GLD.A01(mediaResource))) == null) {
            return 0.0d;
        }
        return number.doubleValue();
    }

    @Override // p000X.HRG
    public C30333EIp BFW(MediaResource mediaResource) {
        C273418w.A0G(this.A03);
        return C117405fV.A01(this.A00, mediaResource);
    }

    @Override // p000X.HRG
    public C152397Aw BMB(Message message) {
        C24750yX.A0G(message, 0);
        return ((C117405fV) C273418w.A0D(this.A03)).A02(this.A00, message);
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
        return montageCard;
    }

    @Override // p000X.HRG
    public Message CsP(Message message) {
        return message;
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
