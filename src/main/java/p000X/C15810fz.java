package p000X;

import android.os.Parcelable;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.0fz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C15810fz implements InterfaceC15800fy {
    public AbstractC15500fO A00;
    public EnumC15550fT A01;
    public C15790fu A02;
    public List A03;

    @Override // p000X.InterfaceC15800fy
    public synchronized void A6n(InterfaceC15540fS interfaceC15540fS, EnumC15550fT enumC15550fT) {
        this.A03.add(interfaceC15540fS);
    }

    @Override // p000X.InterfaceC15800fy
    public InterfaceC15540fS[] AdP(Parcelable parcelable, AbstractC15500fO abstractC15500fO, C17830l5 c17830l5) {
        AbstractC15740fp abstractC15740fp;
        InterfaceC15540fS[] interfaceC15540fSArr;
        C15790fu c15790fu = this.A02;
        EnumC15550fT enumC15550fT = this.A01;
        AbstractC15780ft abstractC15780ft = AbstractC15780ft.$redex_init_class;
        switch (enumC15550fT.ordinal()) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
                C15760fr c15760fr = new C15760fr(enumC15550fT, c15790fu.A00, null, c15790fu.A01, ServerW3CShippingAddressConstants.DEFAULT, false);
                ((AbstractC15740fp) c15760fr).A04 = null;
                ((AbstractC15740fp) c15760fr).A07 = null;
                c15760fr.A08 = null;
                c15760fr.A0A = false;
                c15760fr.A09 = false;
                c15760fr.A0B = false;
                c15760fr.A05 = abstractC15500fO;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                abstractC15740fp = c15760fr;
                break;
            case 4:
                C17140ji c17140ji = c15790fu.A01;
                AbstractC15740fp c15770fs = new C15770fs(EnumC15550fT.A05, c15790fu.A00, null, c17140ji, "Pause", false);
                c15770fs.A04 = null;
                c15770fs.A07 = null;
                abstractC15740fp = c15770fs;
                break;
            default:
                C15790fu.A02.A08("Do not know how to process the given client transaction state state %s", enumC15550fT);
                return null;
        }
        c17830l5.A00 = abstractC15740fp;
        c17830l5.A03 = true;
        synchronized (this) {
            List list = this.A03;
            interfaceC15540fSArr = (InterfaceC15540fS[]) list.toArray(new InterfaceC15540fS[list.size()]);
        }
        return interfaceC15540fSArr;
    }

    @Override // p000X.InterfaceC15800fy
    public AbstractC15500fO Af0() {
        return this.A00;
    }

    @Override // p000X.InterfaceC15800fy
    public EnumC15550fT Aw6() {
        return this.A01;
    }

    @Override // p000X.InterfaceC15800fy
    public boolean Bl3() {
        return false;
    }
}
