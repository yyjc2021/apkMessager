package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.marketplace.plugins.marketplacefolder.toolbarbuttons.MarketplaceFolderTabToolbarButtonImplementation;
import com.facebook.messaging.threadlist.multiselect.broadcast.MultiSelectBroadcastReceiver$BulkActionsConfig;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.GeE, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34721GeE implements InterfaceC89354Es {
    public MarketplaceFolderTabToolbarButtonImplementation A01;
    public Object A02;
    public final Context A03;
    public final C0X0 A04;
    public final FbUserSession A05;
    public final InterfaceC875145m A07;
    public final InterfaceC883249o A08;
    public final MultiSelectBroadcastReceiver$BulkActionsConfig A0A;
    public final MigColorScheme A0B;
    public final C33901cz A0C;
    public final C4H2 A06 = C1Y9.A02;
    public int A00 = -1;
    public final C1YE A09 = C1YE.A01;

    @NeverInline
    public C34721GeE(Context context, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, InterfaceC883249o interfaceC883249o, MultiSelectBroadcastReceiver$BulkActionsConfig multiSelectBroadcastReceiver$BulkActionsConfig, MigColorScheme migColorScheme, C33901cz c33901cz) {
        this.A03 = context;
        this.A05 = fbUserSession;
        this.A04 = c0x0;
        this.A08 = interfaceC883249o;
        this.A07 = interfaceC875145m;
        this.A0A = multiSelectBroadcastReceiver$BulkActionsConfig;
        this.A0B = migColorScheme;
        this.A0C = c33901cz;
    }

    private boolean A00() {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (this.A02 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            String strA00 = AbstractC165597oP.A00(33);
            c1ye.A02("messaging.marketplace.marketplacefolder.toolbarbuttons.MarketplaceFolderTabToolbarButtonImplementation");
            try {
                try {
                    Boolean boolBZU = this.A06.BZU(strA00);
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC182798ix.A00 != i || (bool = AbstractC182798ix.A01) == null) ? AbstractC182798ix.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = this.A03;
                        FbUserSession fbUserSession = this.A05;
                        C24750yX.A0H(context, 1, fbUserSession);
                        MarketplaceFolderTabToolbarButtonImplementation marketplaceFolderTabToolbarButtonImplementation = new MarketplaceFolderTabToolbarButtonImplementation();
                        marketplaceFolderTabToolbarButtonImplementation.A00 = context;
                        marketplaceFolderTabToolbarButtonImplementation.A01 = fbUserSession;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A01 = marketplaceFolderTabToolbarButtonImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A02 = obj;
                } catch (Exception e) {
                    this.A02 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A02 != C1Y5.A03;
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v8, types: [boolean, int] */
    @Override // p000X.InterfaceC89354Es
    public List BHh() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A09;
        c1ye.A05("messaging.navigation.home.tabs.tabtoolbarbutton.TabToolbarButtonInterfaceSpec", "getTabToolbarButtonModel");
        try {
            int i = this.A00;
            int i2 = i;
            if (i == -1) {
                ?? A1N = AnonymousClass001.A1N(A00() ? 1 : 0);
                this.A00 = A1N;
                i2 = A1N;
            }
            ArrayList arrayListA0u = AnonymousClass001.A0u(i2);
            if (A00()) {
                try {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.marketplace.marketplacefolder.toolbarbuttons.MarketplaceFolderTabToolbarButtonImplementation", "getTabToolbarButtonModel");
                    try {
                        MarketplaceFolderTabToolbarButtonImplementation marketplaceFolderTabToolbarButtonImplementation = this.A01;
                        int iA02 = AbstractC93754aD.A0O().A02(EnumC34141dR.A0A);
                        Context context = marketplaceFolderTabToolbarButtonImplementation.A00;
                        Drawable drawable = context.getDrawable(iA02);
                        String string = context.getString(2132022461);
                        if (string == null) {
                            C2N6.A07(string, "contentDescription");
                            throw C0RU.createAndThrow();
                        }
                        if (drawable == null) {
                            throw AnonymousClass001.A0O();
                        }
                        arrayListA0u.add(new C45911zz(null, null, AbstractC45891zx.A00(drawable, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE), null, null, null, string, "Marketplace"));
                    } catch (Exception e) {
                        throw e;
                    }
                } finally {
                    C18P.A18(c1ye);
                }
            }
            while (true) {
                int size = arrayListA0u.size();
                int i3 = this.A00;
                int i4 = i3;
                if (i3 == -1) {
                    ?? A1N2 = AnonymousClass001.A1N(A00() ? 1 : 0);
                    this.A00 = A1N2;
                    i4 = A1N2;
                }
                if (size >= i4) {
                    return arrayListA0u;
                }
                arrayListA0u.add(null);
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC89354Es
    public void Bur(View view, String str, String str2, int i) {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A09;
        c1ye.A05("messaging.navigation.home.tabs.tabtoolbarbutton.TabToolbarButtonInterfaceSpec", "onClick");
        try {
            if (str.equals("Marketplace") && A00()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.marketplace.marketplacefolder.toolbarbuttons.MarketplaceFolderTabToolbarButtonImplementation", "onClick");
                try {
                    try {
                        MarketplaceFolderTabToolbarButtonImplementation marketplaceFolderTabToolbarButtonImplementation = this.A01;
                        Context context = marketplaceFolderTabToolbarButtonImplementation.A00;
                        ((C32846FdE) AbstractC165627oS.A12(context, 99756)).A00(context, marketplaceFolderTabToolbarButtonImplementation.A01, "https://www.facebook.com/marketplace/");
                        C18P.A18(c1ye);
                    } catch (Throwable th) {
                        C18P.A18(c1ye);
                        throw th;
                    }
                } catch (Exception e) {
                    throw e;
                }
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC89354Es
    public void CA4(String str) {
        C18N.A19();
        C18Q.A0R(this.A09);
    }

    @Override // p000X.InterfaceC89354Es
    public boolean CDO(String str) {
        C18N.A19();
        C18Q.A0S(this.A09);
        return false;
    }

    @Override // p000X.InterfaceC89354Es
    public void CeT(C41681s6 c41681s6, String str, String str2, int i) {
        C18N.A19();
        C18Q.A0Q(this.A09);
    }
}
