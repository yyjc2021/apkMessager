package p000X;

import android.content.Context;
import com.facebook.messaging.communitymessaging.threadedreplies.plugins.titlebaroptionsmenu.deleteitem.ThreadedRepliesTitleBarDeleteThreadMenuItemImpl;

/* loaded from: classes7.dex */
public final class GnV implements InterfaceC36376HQb {

    /* renamed from: $t */
    public final int f1882$t;
    public final Object A00;

    public GnV(Object obj, int i) {
        this.f1882$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC36376HQb
    public void Bzi() {
    }

    @Override // p000X.InterfaceC36376HQb
    public void Bzm() {
        if (3 - this.f1882$t == 0) {
            ((HPU) this.A00).CZq();
        }
    }

    @Override // p000X.InterfaceC36376HQb
    public void Bzo() {
        if (1 - this.f1882$t == 0) {
            C18960nH.A0E("ThreadedRepliesTitleBarDeleteThreadMenuItemImpl", "failed to delete reply subthread");
            Context context = ((ThreadedRepliesTitleBarDeleteThreadMenuItemImpl) this.A00).A00;
            C125865w9 c125865w9 = (C125865w9) AbstractC165627oS.A12(context, 49309);
            GD1 gd1A00 = GRP.A00(context);
            gd1A00.A05 = context.getString(2132023193);
            gd1A00.A04 = context.getString(2132023187);
            c125865w9.A01(context, new GRP(gd1A00));
        }
    }

    @Override // p000X.InterfaceC36376HQb
    public void Bzu() {
        switch (this.f1882$t) {
            case 0:
                C23337B4h.A04((C23337B4h) this.A00);
                break;
            case 1:
                ThreadedRepliesTitleBarDeleteThreadMenuItemImpl threadedRepliesTitleBarDeleteThreadMenuItemImpl = (ThreadedRepliesTitleBarDeleteThreadMenuItemImpl) this.A00;
                threadedRepliesTitleBarDeleteThreadMenuItemImpl.A04.AGP();
                threadedRepliesTitleBarDeleteThreadMenuItemImpl.A05.CcD();
                break;
            case 2:
                HPU hpu = ((C34217GDa) this.A00).A05;
                if (hpu != null) {
                    hpu.CZq();
                    break;
                }
                break;
        }
    }
}
