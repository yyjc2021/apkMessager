package p000X;

import android.content.res.Resources;
import com.facebook.messaging.threadview.messagelist.item.adminmessage.CoalescedAdminMessageGameUpdateView;
import com.facebook.widget.text.BetterTextView;

/* loaded from: classes8.dex */
public final class KBX implements InterfaceC162357ib {

    /* renamed from: $t */
    public final int f2384$t;
    public final Object A00;

    public KBX(Object obj, int i) {
        this.f2384$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC162357ib
    public void CZz() throws Resources.NotFoundException {
        InterfaceC187048r6 interfaceC187048r6;
        BetterTextView betterTextView;
        switch (this.f2384$t) {
            case 0:
                C39190IiF c39190IiF = (C39190IiF) this.A00;
                InterfaceC187048r6 interfaceC187048r62 = c39190IiF.A05.A00;
                if (interfaceC187048r62 == null) {
                    throw AnonymousClass001.A0O();
                }
                c39190IiF.A04.setTextColor(interfaceC187048r62.BOW());
                return;
            case 1:
                CoalescedAdminMessageGameUpdateView.A01((CoalescedAdminMessageGameUpdateView) this.A00);
                return;
            default:
                AbstractC39236Ik6 abstractC39236Ik6 = (AbstractC39236Ik6) this.A00;
                if (abstractC39236Ik6 instanceof IYO) {
                    IYO.A03((IYO) abstractC39236Ik6);
                    return;
                }
                if (abstractC39236Ik6 instanceof IYM) {
                    IYM iym = (IYM) abstractC39236Ik6;
                    betterTextView = iym.A07;
                    if (betterTextView == null) {
                        return;
                    }
                    interfaceC187048r6 = ((AbstractC39236Ik6) iym).A00.A00;
                    if (interfaceC187048r6 == null) {
                        throw AnonymousClass001.A0O();
                    }
                } else {
                    if (abstractC39236Ik6 instanceof IYN) {
                        IYN.A01((IYN) abstractC39236Ik6);
                        return;
                    }
                    IYL iyl = (IYL) abstractC39236Ik6;
                    interfaceC187048r6 = ((AbstractC39236Ik6) iyl).A00.A00;
                    betterTextView = iyl.A01;
                    if (betterTextView == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    if (interfaceC187048r6 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                }
                betterTextView.setTextColor(interfaceC187048r6.BOW());
                return;
        }
    }
}
