package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.expandablecomponent.ExpandableBottomSheetContainer;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class C18 extends C4T {
    public Context A00;
    public ColorStateList A01;
    public ColorStateList A02;
    public C0X0 A03;
    public LifecycleOwner A04;
    public FbUserSession A05;
    public C273418w A06;
    public C273418w A07;
    public C41681s6 A08;
    public LithoView A09;
    public EBB A0A;
    public C28121DMu A0B;
    public DYW A0C;
    public C1510271a A0D;
    public C0K4 A0E;
    public C0K4 A0F;

    @Override // p000X.AbstractC42536KBi
    public /* bridge */ /* synthetic */ View A01(ViewGroup viewGroup) {
        C24750yX.A0G(viewGroup, 0);
        Context context = viewGroup.getContext();
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
        this.A08 = c41681s6A0L;
        this.A09 = new LithoView(c41681s6A0L);
        C24750yX.A0C(context);
        C49 c49 = new C49(context, null, 0);
        LithoView lithoView = this.A09;
        if (lithoView == null) {
            C24750yX.A0O("contentView");
            throw C0RU.createAndThrow();
        }
        c49.A0Z(lithoView, null);
        C28121DMu c28121DMu = new C28121DMu();
        c28121DMu.A00 = c49;
        c28121DMu.A01 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0B = c28121DMu;
        this.A0D = new C1510271a(c28121DMu);
        ExpandableBottomSheetContainer expandableBottomSheetContainer = ((AbstractC39182Ii6) c49).A04;
        if (expandableBottomSheetContainer != null) {
            expandableBottomSheetContainer.A01 = c28121DMu;
        }
        return c49;
    }

    @Override // p000X.AbstractC42536KBi, p000X.InterfaceC164997nA
    public boolean Bqr() {
        View view = ((AbstractC42536KBi) this).A00;
        if (view != null) {
            return ((AbstractC39182Ii6) view).A0f();
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.C4T, p000X.AbstractC42536KBi, p000X.InterfaceC164997nA
    public void CB2(ParcelableSecondaryData parcelableSecondaryData) {
        super.CB2(parcelableSecondaryData);
        ((C42698KHq) this.A0E.getValue()).A00 = (AbstractC39182Ii6) ((AbstractC42536KBi) this).A00;
    }

    @Override // p000X.AbstractC42536KBi, p000X.InterfaceC164997nA
    public void CxQ(MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 0);
        View view = ((AbstractC42536KBi) this).A00;
        if (view == null) {
            throw AnonymousClass001.A0O();
        }
        ((AbstractC39182Ii6) view).A0c(migColorScheme);
        C1282762f c1282762f = new C1282762f();
        c1282762f.A01(migColorScheme.B5o());
        this.A01 = c1282762f.A00();
        C1282762f c1282762f2 = new C1282762f();
        c1282762f2.A01(migColorScheme.B7S());
        this.A02 = c1282762f2.A00();
    }

    @Override // p000X.AbstractC42536KBi, p000X.InterfaceC164997nA
    public boolean D84() {
        if (((AbstractC42536KBi) this).A00 != null) {
            return !((AbstractC39182Ii6) r0).A0g();
        }
        throw AnonymousClass001.A0O();
    }
}
