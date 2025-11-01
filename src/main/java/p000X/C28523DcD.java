package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.user.model.UserKey;
import kotlin.jvm.functions.Function1;

/* renamed from: X.DcD, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28523DcD implements C4LW {

    /* renamed from: $t */
    public final int f1388$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C28523DcD(int i, int i2, Object obj, Object obj2, Object obj3) {
        this.f1388$t = i2;
        this.A03 = obj;
        this.A02 = obj2;
        this.A01 = obj3;
        this.A00 = i;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        switch (this.f1388$t) {
            case 0:
                C24750yX.A0G(th, 0);
                break;
            case 1:
                C24750yX.A0G(th, 0);
                C18960nH.A0Q(AbstractC36434HSp.A00(36), th, "Failed to get updatedImageRequest from ImagePipelineWrapper");
                break;
            default:
                C24750yX.A0G(th, 0);
                C78353kW c78353kW = C78343kV.A03;
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append(AbstractC165597oP.A00(303));
                c78353kW.A03(AbstractC165597oP.A00(287), AnonymousClass001.A0b(this.A02, sbA0k), th, new Object[0]);
                ((Function1) this.A01).invoke(C91U.A00());
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0094, code lost:
    
        if (r7 == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0096, code lost:
    
        r9 = r16.A00;
        r14 = r2.A04;
        r4 = r2.A07();
        r3 = (p000X.C5Q4) p000X.C273418w.A0D(r4.A01);
        p000X.C24750yX.A0G(r4.A00, 0);
        r1 = p000X.C18N.A0f();
        r7 = p000X.C5Q4.A01(r3);
        r3 = p000X.C18N.A0P(r7, 0);
        r6 = new p000X.C1070751e(r3);
        r8 = p000X.AbstractC1070851f.A00("runTamClientAttachmentGetCountInRange", p000X.C18M.A00(11));
        r6.A00 = r8;
        p000X.C18N.A1U(p000X.C18P.A1V(r6, r3, new p000X.C59060ThZ(r6, r7, r8, r9, r2.A0G.A01, r12, r14 - 1), false), r8);
        p000X.C22388Ako.A04(r6, r1, 96);
        p000X.C27859DAp.A04(r2, p000X.C28534DcO.A00(r2, 24), r1);
        r2.A04 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ef, code lost:
    
        if (r8 != false) goto L28;
     */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        boolean z;
        long jA06;
        Number number;
        switch (this.f1388$t) {
            case 0:
                ECS ecs = (ECS) obj;
                if (ecs != null) {
                    z = ecs.mResultSet.getBoolean(0, 2);
                    jA06 = AbstractC22353AkE.A06(ecs);
                } else {
                    z = false;
                    jA06 = Long.MIN_VALUE;
                }
                C27859DAp c27859DAp = (C27859DAp) this.A03;
                if (jA06 < c27859DAp.A04) {
                    Boolean bool = (Boolean) this.A02;
                    if (bool != null && (number = (Number) this.A01) != null && C18N.A1X(C1CO.A08(), 36323899926926168L)) {
                        if (z) {
                            boolean z2 = jA06 < number.longValue();
                            if (bool.booleanValue()) {
                            }
                        }
                        c27859DAp.A08();
                        break;
                    }
                }
                break;
            case 1:
                C2CD c2cd = (C2CD) obj;
                if (c2cd == null) {
                    C18960nH.A0E(AbstractC36434HSp.A00(36), "updatedImageRequest is null");
                    break;
                } else {
                    KD4 kd4 = (KD4) this.A03;
                    InterfaceC44621Kzf interfaceC44621Kzf = kd4.A0H;
                    Uri uri = c2cd.A05;
                    int i = this.A00;
                    MediaResource mediaResource = (MediaResource) this.A02;
                    interfaceC44621Kzf.D2k(uri, new C40821JTx((C40820JTw) this.A01), EnumC131556Ha.A04, C5VV.A04, mediaResource.A0v, i);
                    kd4.A0D.A00();
                    kd4.A0F.D9g();
                    kd4.A0C.A00.A0T();
                    kd4.A0I = mediaResource;
                    break;
                }
            default:
                InterfaceC78183kB interfaceC78183kB = (InterfaceC78183kB) obj;
                if (interfaceC78183kB != null && !AbstractC165607oQ.A1a(interfaceC78183kB.BMX())) {
                    int i2 = this.A00;
                    Uri uri2 = (Uri) C18N.A0p(interfaceC78183kB.BMH(i2, i2));
                    C176118Ka c176118Ka = (C176118Ka) this.A03;
                    C36552HYf c36552HYf = (C36552HYf) C273418w.A0D(c176118Ka.A0H);
                    C24750yX.A0F(uri2);
                    UserKey userKey = (UserKey) this.A02;
                    C24750yX.A0F(userKey);
                    FbUserSession fbUserSession = c176118Ka.A0B;
                    Object obj2 = this.A01;
                    c36552HYf.A00(uri2, fbUserSession, userKey, new C187098rB(obj2, 3), new C190528y9(obj2, 11));
                    break;
                } else {
                    ((Function1) this.A01).invoke(C91U.A00());
                    break;
                }
                break;
        }
    }
}
