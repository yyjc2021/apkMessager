package p000X;

import android.R;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.base.Preconditions;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes8.dex */
public final class KD6 implements InterfaceC44525Ky7 {
    public FbUserSession A00;
    public DialogC37024HhJ A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C42041JuR A05;
    public C40653JMv A06;
    public JVV A07;
    public InterfaceC44557Kyd A08;
    public InterfaceC44621Kzf A09;
    public C6HV A0A;
    public MediaResource A0B;
    public Set A0C;
    public boolean A0D;

    public static final void A00(FbUserSession fbUserSession, KD6 kd6, MediaResource mediaResource, EFY efy, int i) {
        C32993Fgs c32993Fgs = (C32993Fgs) C273418w.A0D(kd6.A04);
        KCH kch = new KCH(fbUserSession, kd6, mediaResource, efy, i);
        C93784aG c93784aG = c32993Fgs.A08;
        Context context = c32993Fgs.A00;
        C37893Hzj c37893HzjA05 = c93784aG.A05(context);
        c37893HzjA05.A03(2132028782);
        c37893HzjA05.A0A(context.getString(2132028781));
        c37893HzjA05.A04(DialogInterfaceOnClickListenerC42096JvP.A00(kch, 11), R.string.cancel);
        c37893HzjA05.A05(DialogInterfaceOnClickListenerC42096JvP.A00(kch, 12), 2132021946);
        Jv5 jv5 = new Jv5(kch, 0);
        JXT jxt = ((C41804Jnv) c37893HzjA05).A01;
        jxt.A01 = jv5;
        jxt.A0I = true;
        DialogC37024HhJ dialogC37024HhJA00 = c37893HzjA05.A00();
        try {
            dialogC37024HhJA00.show();
        } catch (Throwable unused) {
        }
        kd6.A01 = dialogC37024HhJA00;
    }

    public void A01() {
        MediaResource mediaResource = this.A0B;
        if (mediaResource != null) {
            this.A08.BSP();
            this.A09.AFO();
            C42041JuR c42041JuR = this.A05;
            if (c42041JuR.A14()) {
                C5VS c5vs = new C5VS();
                c5vs.A08(mediaResource);
                Preconditions.checkNotNull(c42041JuR.A0R);
                C40756JRb c40756JRb = c42041JuR.A0R.A08.A02;
                if (c40756JRb != null && c40756JRb.A02) {
                    c5vs.A02 = c40756JRb.A01;
                    c5vs.A01 = c40756JRb.A00;
                }
                MediaResource mediaResourceA0p = AbstractC93734aB.A0p(c5vs);
                A02(mediaResource);
                this.A0C.add(mediaResourceA0p);
            } else {
                this.A07.A00(mediaResource);
                A02(mediaResource);
            }
            c42041JuR.A0e();
            JVV jvv = this.A07;
            boolean z = !this.A0C.isEmpty();
            C42349K4c c42349K4c = jvv.A00;
            CallerContext callerContext = C42349K4c.A1j;
            c42349K4c.A1B.A06(z);
            this.A0B = null;
        }
    }

    public void A02(MediaResource mediaResource) {
        Set set = this.A0C;
        Iterator it = set.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            MediaResource mediaResourceA0q = AbstractC93734aB.A0q(it);
            if (C24750yX.areEqual(mediaResource.A0G, mediaResourceA0q != null ? mediaResourceA0q.A0G : null) && mediaResource.A0R == mediaResourceA0q.A0R) {
                set.remove(mediaResourceA0q);
                break;
            }
        }
        JVV jvv = this.A07;
        boolean z = !set.isEmpty();
        C42349K4c c42349K4c = jvv.A00;
        CallerContext callerContext = C42349K4c.A1j;
        c42349K4c.A1B.A06(z);
        if (mediaResource.equals(this.A0B)) {
            DialogC37024HhJ dialogC37024HhJ = this.A01;
            if (dialogC37024HhJ != null) {
                dialogC37024HhJ.dismiss();
            }
            this.A01 = null;
            this.A0B = null;
        }
    }

    @Override // p000X.InterfaceC44525Ky7
    public Set B1E() {
        return this.A0C;
    }

    @Override // p000X.InterfaceC44525Ky7
    public boolean BZO() {
        return this.A0D;
    }

    @Override // p000X.InterfaceC44525Ky7
    public void DKK(FbUserSession fbUserSession, C40821JTx c40821JTx, EnumC131556Ha enumC131556Ha, MediaResource mediaResource, int i, boolean z) {
        boolean zA1Y = AbstractC22357AkI.A1Y(enumC131556Ha);
        C273418w.A0G(this.A02);
        ((JYD) C273418w.A0D(this.A03)).A01(fbUserSession, new KCF(fbUserSession, C273518x.A00(114875), c40821JTx, this, enumC131556Ha, mediaResource, i, z), mediaResource, zA1Y);
    }
}
