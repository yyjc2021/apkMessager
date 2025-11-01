package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel$updateAvatarImage$1;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class C0C extends AbstractC27651CzM {
    public final Context A00;
    public final C0X0 A01;
    public final C2ON A02;
    public final FbUserSession A03;
    public final InterfaceC875145m A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final EnumC25885CIf A09;
    public final AiBotCreationViewModel A0A;
    public final C22367AkT A0B;
    public final C93784aG A0C;
    public final String A0D;

    public C0C(Context context, C0X0 c0x0, C2ON c2on, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, EnumC25885CIf enumC25885CIf, AiBotCreationViewModel aiBotCreationViewModel, String str, String str2) {
        C18O.A1O(fbUserSession, 2, interfaceC875145m);
        C24750yX.A0G(enumC25885CIf, 8);
        super.A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = context;
        this.A03 = fbUserSession;
        this.A0D = str2;
        this.A01 = c0x0;
        this.A04 = interfaceC875145m;
        this.A0A = aiBotCreationViewModel;
        this.A09 = enumC25885CIf;
        this.A02 = c2on;
        this.A0B = C18O.A0G();
        this.A0C = AbstractC22358AkJ.A0l();
        this.A05 = AbstractC22354AkF.A0U(context);
        this.A06 = AbstractC22354AkF.A0R();
        this.A07 = C273318u.A00(82351);
        this.A08 = C273318u.A00(82352);
    }

    public static final DA3 A00(C0C c0c) {
        return AbstractC22358AkJ.A0X(c0c.A06);
    }

    public static final String A01(C0C c0c) {
        AiBotCreationViewModel aiBotCreationViewModel = c0c.A0A;
        return aiBotCreationViewModel != null ? aiBotCreationViewModel.A0H() : "CUSTOM_AI";
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x00be A[PHI: r2
      0x00be: PHI (r2v1 java.lang.Boolean) = (r2v0 java.lang.Boolean), (r2v7 java.lang.Boolean), (r2v7 java.lang.Boolean), (r2v7 java.lang.Boolean) binds: [B:144:0x00ba, B:105:0x0021, B:115:0x004a, B:117:0x0054] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(EnumC25960CLg enumC25960CLg, C0C c0c, String str, String str2, String str3) {
        Boolean boolValueOf;
        int iOrdinal;
        C22367AkT c22367AkT;
        InterfaceC875145m interfaceC875145m;
        Fragment b5s;
        String str4;
        Object next;
        EnumC25960CLg enumC25960CLg2;
        C23896BPy c23896BPy;
        AiBotCreationViewModel aiBotCreationViewModel = c0c.A0A;
        if (aiBotCreationViewModel != null && (c23896BPy = aiBotCreationViewModel.A07) != null) {
            int iA00 = AbstractC27814D5p.A00(c23896BPy, enumC25960CLg);
            if (iA00 != -1) {
                boolean z = iA00 < c23896BPy.A02.size() - 1;
                boolValueOf = Boolean.valueOf(z);
            }
            AbstractC22352AkD.A18(b5s, interfaceC875145m, str4);
        }
        boolValueOf = null;
        if (aiBotCreationViewModel == null) {
            iOrdinal = -1;
            if (iOrdinal != 3) {
                if (str3 == null || (c22367AkT = c0c.A0B) == null) {
                    return;
                }
                c22367AkT.A0R(c0c.A02, c0c.A04, str3, false);
                return;
            }
            if (iOrdinal != 2) {
                if (str3 == null || !C18O.A1Y(boolValueOf, false) || c0c.A0B == null) {
                    return;
                }
                interfaceC875145m = c0c.A04;
                C24750yX.A0G(interfaceC875145m, 0);
                b5s = new B5Q();
                str4 = B5Q.__redex_internal_original_name;
            } else {
                if (str == null || str3 == null || c0c.A0B == null) {
                    return;
                }
                interfaceC875145m = c0c.A04;
                C24750yX.A0G(interfaceC875145m, 0);
                b5s = new B5S();
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putString("UgcEnhancedCreationAvatarFragment.persona_id", str);
                b5s.setArguments(bundleA0G);
                str4 = B5S.__redex_internal_original_name;
            }
        }
        AbstractC22352AkD.A18(b5s, interfaceC875145m, str4);
        C23896BPy c23896BPy2 = aiBotCreationViewModel.A07;
        if (c23896BPy2 != null) {
            List list = c23896BPy2.A02;
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                EnumC25960CLg enumC25960CLg3 = (EnumC25960CLg) next;
                if (C24750yX.areEqual(enumC25960CLg3 != null ? enumC25960CLg3.stepName : null, enumC25960CLg.stepName)) {
                    break;
                }
            }
            int iIndexOf = list.indexOf(next);
            if (iIndexOf < AnonymousClass001.A05(list) && (enumC25960CLg2 = (EnumC25960CLg) list.get(iIndexOf + 1)) != null) {
                iOrdinal = enumC25960CLg2.ordinal();
                if (iOrdinal != 4) {
                    if (iOrdinal != 5) {
                        if (iOrdinal == 1) {
                            if (str2 == null || str3 == null || c0c.A0B == null) {
                                return;
                            }
                            interfaceC875145m = c0c.A04;
                            C24750yX.A0G(interfaceC875145m, 0);
                            b5s = new B5J();
                            Bundle bundleA0G2 = C18N.A0G();
                            bundleA0G2.putString("UgcEnhancedCreationPersonalityFragment.description", str2);
                            b5s.setArguments(bundleA0G2);
                            str4 = B5J.__redex_internal_original_name;
                        }
                    } else {
                        if (str3 == null || c0c.A0B == null) {
                            return;
                        }
                        interfaceC875145m = c0c.A04;
                        C24750yX.A0G(interfaceC875145m, 0);
                        b5s = new B5H();
                        str4 = B5H.__redex_internal_original_name;
                    }
                } else {
                    if (str == null || str3 == null || c0c.A0B == null) {
                        return;
                    }
                    interfaceC875145m = c0c.A04;
                    C24750yX.A0G(interfaceC875145m, 0);
                    b5s = new B5I();
                    str4 = B5I.__redex_internal_original_name;
                }
            }
            if (iOrdinal != 3) {
            }
        }
        AbstractC22352AkD.A18(b5s, interfaceC875145m, str4);
    }

    public static final void A03(C0C c0c, int i, int i2, boolean z, boolean z2) {
        if (!z) {
            c0c.A0A();
            return;
        }
        C93784aG c93784aG = c0c.A0C;
        Context context = c0c.A00;
        C23061AwO c23061AwOA04 = c93784aG.A04(context);
        AbstractC22355AkG.A14(context.getResources(), c23061AwOA04, i);
        AbstractC22354AkF.A13(context.getResources(), c23061AwOA04, i2);
        c23061AwOA04.A0G(new DBU(0, c0c, z2), context.getResources().getString(2132018418));
        c23061AwOA04.A0E(DialogInterfaceOnClickListenerC27880DBu.A00, context.getResources().getString(2132018342));
        AbstractC22355AkG.A17(c23061AwOA04);
    }

    public static final void A04(C0C c0c, MediaResource mediaResource, String str) {
        C03R c03r;
        C03R c03r2;
        P1K p1k;
        Bitmap bitmapDecodeFile;
        C0WC c0wc;
        C27741D2c c27741D2c = (C27741D2c) AbstractC272018e.A05(82606);
        AiBotCreationViewModel aiBotCreationViewModel = c0c.A0A;
        C03R c03r3 = null;
        BSd bSd = (aiBotCreationViewModel == null || (c0wc = aiBotCreationViewModel.A0L) == null) ? null : (BSd) c0wc.getValue();
        FbUserSession fbUserSession = c0c.A03;
        Uri uri = mediaResource.A0G;
        if (bSd != null) {
            c03r = bSd.A0B;
            c03r3 = bSd.A0C;
        } else {
            c03r = null;
        }
        C24750yX.A0G(fbUserSession, 0);
        String string = null;
        if (uri != null && c03r != null && c03r3 != null && (bitmapDecodeFile = BitmapFactory.decodeFile(uri.getPath())) != null) {
            double dA00 = AbstractC22357AkI.A00(c03r) - (AbstractC22357AkI.A00(c03r3) / 2.0d);
            double dA002 = AbstractC22356AkH.A00(c03r) - (AbstractC22356AkH.A00(c03r3) / 2.0d);
            int width = (int) (dA00 * bitmapDecodeFile.getWidth());
            if (width < 0) {
                width = 0;
            }
            int height = (int) (dA002 * bitmapDecodeFile.getHeight());
            if (height < 0) {
                height = 0;
            }
            int width2 = bitmapDecodeFile.getWidth();
            int height2 = bitmapDecodeFile.getHeight();
            if (width2 > height2) {
                width2 = height2;
            }
            int iA00 = (int) (AbstractC22357AkI.A00(c03r3) * bitmapDecodeFile.getWidth());
            if (iA00 > width2) {
                iA00 = width2;
            }
            int width3 = bitmapDecodeFile.getWidth() - iA00;
            if (width > width3) {
                width = width3;
            }
            int height3 = bitmapDecodeFile.getHeight() - iA00;
            if (height > height3) {
                height = height3;
            }
            Uri uriA00 = C27741D2c.A00(fbUserSession, ((C4KU) C273418w.A0D(c27741D2c.A00)).A05(bitmapDecodeFile, width, height, iA00, iA00));
            if (!C24750yX.areEqual(uriA00, Uri.EMPTY)) {
                string = uriA00.toString();
            }
        }
        if (aiBotCreationViewModel != null) {
            String strA03 = C24750yX.A03(uri);
            String str2 = mediaResource.A0j;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = mediaResource.A0k;
            String str4 = str3;
            if (str3 == null) {
                str4 = "";
            }
            AbstractC42681u7.A02(null, null, new AiBotCreationViewModel$updateAvatarImage$1(aiBotCreationViewModel, strA03, str4, string, str2, str3, str, null, false), ViewModelKt.getViewModelScope(aiBotCreationViewModel), 3);
            C0WC c0wc2 = aiBotCreationViewModel.A0L;
            C03R c03r4 = ((BSd) c0wc2.getValue()).A0B;
            if (c03r4 == null || (c03r2 = ((BSd) c0wc2.getValue()).A0C) == null || (p1k = ((BSd) c0wc2.getValue()).A00) == null) {
                return;
            }
            AbstractC42681u7.A02(null, null, new C22561Ang(aiBotCreationViewModel, c03r2, p1k, c03r4, (InterfaceC09350Kg) null, 17), ViewModelKt.getViewModelScope(aiBotCreationViewModel), 3);
        }
    }

    public static final void A05(C0C c0c, String str) {
        Context context = c0c.A00;
        context.getResources();
        c0c.A0C.A04(context);
        C272118f.A01(66034);
        c0c.A0M();
        if (c0c.A0B != null) {
            InterfaceC875145m interfaceC875145m = c0c.A04;
            C2ON c2on = C2ON.A0q;
            C24750yX.A0G(interfaceC875145m, 0);
            C23356B5c c23356B5c = new C23356B5c();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString("UgcProfileCreationFragment.persona_id", str);
            bundleA0G.putSerializable("UgcProfileCreationFragment.entry_point", c2on);
            c23356B5c.setArguments(bundleA0G);
            AbstractC22352AkD.A18(c23356B5c, interfaceC875145m, C23356B5c.__redex_internal_original_name);
        }
    }

    public static final void A06(C0C c0c, String str, String str2, String str3, String str4, Function2 function2, boolean z) {
        BSV bsv = new BSV((Integer) null, (Integer) null, str, str2, str3, 112, false);
        C22367AkT c22367AkT = c0c.A0B;
        if (c22367AkT != null) {
            Context context = c0c.A00;
            C0X0 c0x0 = c0c.A01;
            CKZ ckz = CKZ.A03;
            AiBotCreationViewModel aiBotCreationViewModel = c0c.A0A;
            c22367AkT.A07(context, c0x0, null, bsv, null, ckz, null, aiBotCreationViewModel != null ? aiBotCreationViewModel.A0B : null, str4, function2, false, false, z);
        }
    }

    public static final void A07(C0C c0c, Function0 function0) {
        C93784aG c93784aG = c0c.A0C;
        Context context = c0c.A00;
        C23061AwO c23061AwOA04 = c93784aG.A04(context);
        AbstractC22355AkG.A14(context.getResources(), c23061AwOA04, 2132023796);
        AbstractC22354AkF.A13(context.getResources(), c23061AwOA04, 2132023795);
        DDF.A01(c23061AwOA04, context.getResources().getString(2132023794), function0, 8);
        c23061AwOA04.A0E(DialogInterfaceOnClickListenerC27881DBv.A00, context.getResources().getString(2132023793));
        AbstractC22355AkG.A17(c23061AwOA04);
    }
}
