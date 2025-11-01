package p000X;

import java.util.Collections;
import java.util.concurrent.Executor;
import org.json.JSONException;

/* renamed from: X.NmS */
/* loaded from: classes9.dex */
public final class C49342NmS implements InterfaceC55930Rsg {

    /* renamed from: $t */
    public final int f2879$t;
    public final Object A00;

    public C49342NmS(Object obj, int i) {
        this.f2879$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC55930Rsg
    public void BtI() {
        AbstractC62992t9 abstractC62992t9;
        C52312PkR c52312PkR;
        Executor executorA14;
        Runnable o78;
        switch (this.f2879$t) {
            case 0:
                executorA14 = C18N.A14(((RunnableC50184OFs) this.A00).A00.A02);
                o78 = new O78(this);
                executorA14.execute(o78);
                return;
            case 1:
                OFM ofm = (OFM) this.A00;
                String strA0k = AbstractC10760Rg.A0k("Upload of file ", ofm.A03, " Cancelled.");
                abstractC62992t9 = ofm.A02;
                C24750yX.A0G(strA0k, 1);
                c52312PkR = new C52312PkR(null, null, strA0k, Collections.emptyMap(), 0, 0L, true, false);
                break;
            case 2:
                abstractC62992t9 = ((OFT) this.A00).A02;
                c52312PkR = new C52312PkR(null, new Exception("Upload Cancelled"), "Upload of IDV file Cancelled.", Collections.emptyMap(), 0, 0L, true, false);
                break;
            case 3:
                abstractC62992t9 = (AbstractC62992t9) this.A00;
                c52312PkR = new C52312PkR(null, new Exception("Upload Cancelled"), "Upload of pass through file Cancelled.", Collections.emptyMap(), 0, 0L, true, false);
                break;
            default:
                executorA14 = C18N.A14(((OG3) this.A00).A07.A02);
                o78 = new O9Q(this);
                executorA14.execute(o78);
                return;
        }
        abstractC62992t9.setException(c52312PkR);
    }

    @Override // p000X.InterfaceC55930Rsg
    public void Bwf(C53928Qj7 c53928Qj7) throws JSONException {
        Executor executorA14;
        Runnable o9r;
        AbstractC62992t9 abstractC62992t9;
        switch (this.f2879$t) {
            case 0:
                try {
                    C18N.A14(((RunnableC50184OFs) this.A00).A00.A02).execute(new OAA(this, C18N.A18(c53928Qj7.A03).getString("h")));
                    break;
                } catch (JSONException unused) {
                    executorA14 = C18N.A14(((RunnableC50184OFs) this.A00).A00.A02);
                    o9r = new O79(this);
                    executorA14.execute(o9r);
                    return;
                }
            case 1:
                abstractC62992t9 = ((OFM) this.A00).A02;
                abstractC62992t9.set(c53928Qj7);
                break;
            case 2:
                abstractC62992t9 = ((OFT) this.A00).A02;
                abstractC62992t9.set(c53928Qj7);
                break;
            case 3:
                C24750yX.A0G(c53928Qj7, 0);
                abstractC62992t9 = (AbstractC62992t9) this.A00;
                abstractC62992t9.set(c53928Qj7);
                break;
            default:
                try {
                    C18N.A14(((OG3) this.A00).A07.A02).execute(new RunnableC50104OCq(this, C18N.A18(c53928Qj7.A03)));
                    break;
                } catch (JSONException unused2) {
                    executorA14 = C18N.A14(((OG3) this.A00).A07.A02);
                    o9r = new O9R(this);
                    executorA14.execute(o9r);
                    return;
                }
        }
    }

    @Override // p000X.InterfaceC55930Rsg
    public void C4V(C52312PkR c52312PkR) {
        AbstractC62992t9 abstractC62992t9;
        Executor executorA14;
        Runnable oa9;
        switch (this.f2879$t) {
            case 0:
                executorA14 = C18N.A14(((RunnableC50184OFs) this.A00).A00.A02);
                oa9 = new OA9(c52312PkR, this);
                executorA14.execute(oa9);
                return;
            case 1:
                abstractC62992t9 = ((OFM) this.A00).A02;
                break;
            case 2:
                abstractC62992t9 = ((OFT) this.A00).A02;
                break;
            case 3:
                C24750yX.A0G(c52312PkR, 0);
                abstractC62992t9 = (AbstractC62992t9) this.A00;
                break;
            default:
                executorA14 = C18N.A14(((OG3) this.A00).A07.A02);
                oa9 = new RunnableC50103OCp(c52312PkR, this);
                executorA14.execute(oa9);
                return;
        }
        abstractC62992t9.setException(c52312PkR);
    }

    @Override // p000X.InterfaceC55930Rsg
    public void CMr(float f) {
        Executor executorA14;
        Runnable oa8;
        switch (this.f2879$t) {
            case 0:
                executorA14 = C18N.A14(((RunnableC50184OFs) this.A00).A00.A02);
                oa8 = new OA8(this, f);
                break;
            case 1:
            case 2:
            case 3:
            default:
                return;
            case 4:
                executorA14 = C18N.A14(((OG3) this.A00).A07.A02);
                oa8 = new RunnableC50102OCo(this, f);
                break;
        }
        executorA14.execute(oa8);
    }

    @Override // p000X.InterfaceC55930Rsg
    public void onStart() {
    }
}
