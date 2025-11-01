package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.nativepagereply.plugins.core.tabtoolbarbuttons.camerabutton.CameraButtonLoadingScreenImplementation;
import com.facebook.messaging.nativepagereply.plugins.core.tabtoolbarbuttons.composerbutton.ComposerButtonLoadingScreenImplementation;
import com.facebook.messaging.threadlist.multiselect.broadcast.MultiSelectBroadcastReceiver$BulkActionsConfig;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.GeG, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34723GeG implements InterfaceC89354Es {
    public CameraButtonLoadingScreenImplementation A01;
    public ComposerButtonLoadingScreenImplementation A02;
    public Object A03;
    public Object A04;
    public final Context A05;
    public final C0X0 A06;
    public final FbUserSession A07;
    public final InterfaceC875145m A09;
    public final InterfaceC883249o A0A;
    public final MultiSelectBroadcastReceiver$BulkActionsConfig A0C;
    public final MigColorScheme A0D;
    public final C33901cz A0E;
    public final C4H2 A08 = C1Y9.A02;
    public int A00 = -1;
    public final C1YE A0B = C1YE.A01;

    @NeverInline
    public C34723GeG(Context context, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, InterfaceC883249o interfaceC883249o, MultiSelectBroadcastReceiver$BulkActionsConfig multiSelectBroadcastReceiver$BulkActionsConfig, MigColorScheme migColorScheme, C33901cz c33901cz) {
        this.A05 = context;
        this.A07 = fbUserSession;
        this.A06 = c0x0;
        this.A0A = interfaceC883249o;
        this.A09 = interfaceC875145m;
        this.A0C = multiSelectBroadcastReceiver$BulkActionsConfig;
        this.A0D = migColorScheme;
        this.A0E = c33901cz;
    }

    private boolean A00() {
        boolean zBooleanValue;
        Object obj;
        if (this.A03 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0B;
            String strA00 = C18M.A00(26);
            c1ye.A02("messaging.nativepagereply.core.tabtoolbarbuttons.camerabutton.CameraButtonLoadingScreenImplementation");
            try {
                try {
                    Boolean boolBZU = this.A08.BZU(strA00);
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA00 = C2AN.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : C2AN.A01(c1ye, atomicIntegerA15, i);
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = this.A07;
                        Context context = this.A05;
                        C24750yX.A0H(fbUserSession, 1, context);
                        CameraButtonLoadingScreenImplementation cameraButtonLoadingScreenImplementation = new CameraButtonLoadingScreenImplementation();
                        cameraButtonLoadingScreenImplementation.A01 = fbUserSession;
                        cameraButtonLoadingScreenImplementation.A00 = context;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A01 = cameraButtonLoadingScreenImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A03 = obj;
                } catch (Exception e) {
                    this.A03 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A03 != C1Y5.A03;
    }

    private boolean A01() {
        boolean zBooleanValue;
        Object obj;
        if (this.A04 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0B;
            String strA00 = C18M.A00(26);
            c1ye.A02("messaging.nativepagereply.core.tabtoolbarbuttons.composerbutton.ComposerButtonLoadingScreenImplementation");
            try {
                try {
                    Boolean boolBZU = this.A08.BZU(strA00);
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA00 = C2AN.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : C2AN.A01(c1ye, atomicIntegerA15, i);
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = this.A07;
                        Context context = this.A05;
                        C24750yX.A0H(fbUserSession, 1, context);
                        ComposerButtonLoadingScreenImplementation composerButtonLoadingScreenImplementation = new ComposerButtonLoadingScreenImplementation();
                        composerButtonLoadingScreenImplementation.A01 = fbUserSession;
                        composerButtonLoadingScreenImplementation.A00 = context;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A02 = composerButtonLoadingScreenImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A04 = obj;
                } catch (Exception e) {
                    this.A04 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A04 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x007e A[Catch: all -> 0x00f8, TRY_LEAVE, TryCatch #1 {all -> 0x00f8, blocks: (B:3:0x0010, B:5:0x0015, B:7:0x001d, B:9:0x0023, B:10:0x0025, B:11:0x0027, B:13:0x0031, B:20:0x0075, B:36:0x00cd, B:37:0x00d0, B:21:0x0078, B:23:0x007e, B:38:0x00d1, B:39:0x00d4, B:41:0x00dc, B:43:0x00e4, B:45:0x00ea, B:46:0x00ec, B:48:0x00f0, B:14:0x0039, B:16:0x0052, B:18:0x0058, B:19:0x0070, B:32:0x00c9, B:29:0x00bd, B:34:0x00cb, B:24:0x0086, B:26:0x009f, B:28:0x00a5, B:31:0x00c5), top: B:55:0x0010, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00dc A[Catch: all -> 0x00f8, TRY_LEAVE, TryCatch #1 {all -> 0x00f8, blocks: (B:3:0x0010, B:5:0x0015, B:7:0x001d, B:9:0x0023, B:10:0x0025, B:11:0x0027, B:13:0x0031, B:20:0x0075, B:36:0x00cd, B:37:0x00d0, B:21:0x0078, B:23:0x007e, B:38:0x00d1, B:39:0x00d4, B:41:0x00dc, B:43:0x00e4, B:45:0x00ea, B:46:0x00ec, B:48:0x00f0, B:14:0x0039, B:16:0x0052, B:18:0x0058, B:19:0x0070, B:32:0x00c9, B:29:0x00bd, B:34:0x00cb, B:24:0x0086, B:26:0x009f, B:28:0x00a5, B:31:0x00c5), top: B:55:0x0010, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f0 A[Catch: all -> 0x00f8, LOOP:0: B:39:0x00d4->B:48:0x00f0, LOOP_END, TRY_LEAVE, TryCatch #1 {all -> 0x00f8, blocks: (B:3:0x0010, B:5:0x0015, B:7:0x001d, B:9:0x0023, B:10:0x0025, B:11:0x0027, B:13:0x0031, B:20:0x0075, B:36:0x00cd, B:37:0x00d0, B:21:0x0078, B:23:0x007e, B:38:0x00d1, B:39:0x00d4, B:41:0x00dc, B:43:0x00e4, B:45:0x00ea, B:46:0x00ec, B:48:0x00f0, B:14:0x0039, B:16:0x0052, B:18:0x0058, B:19:0x0070, B:32:0x00c9, B:29:0x00bd, B:34:0x00cb, B:24:0x0086, B:26:0x009f, B:28:0x00a5, B:31:0x00c5), top: B:55:0x0010, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f4 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    @Override // p000X.InterfaceC89354Es
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List BHh() {
        int size;
        int i;
        int i2;
        String string;
        String str;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0B;
        c1ye.A05("messaging.navigation.home.tabs.tabtoolbarbutton.TabToolbarButtonInterfaceSpec", "getTabToolbarButtonModel");
        try {
            int i3 = this.A00;
            int i4 = i3;
            if (i3 == -1) {
                ?? A1N = AnonymousClass001.A1N(A00() ? 1 : 0);
                int i5 = A1N;
                if (A01()) {
                    i5 = A1N + 1;
                }
                this.A00 = i5;
                i4 = i5;
            }
            ArrayList arrayListA0u = AnonymousClass001.A0u(i4);
            try {
                if (A00()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.nativepagereply.core.tabtoolbarbuttons.camerabutton.CameraButtonLoadingScreenImplementation", "getTabToolbarButtonModel");
                    try {
                        CameraButtonLoadingScreenImplementation cameraButtonLoadingScreenImplementation = this.A01;
                        int iA02 = AbstractC93754aD.A0O().A02(EnumC34141dR.A0l);
                        Context context = cameraButtonLoadingScreenImplementation.A00;
                        string = context.getString(2132019668);
                        str = "contentDescription";
                        if (string != null) {
                            Drawable drawable = context.getDrawable(iA02);
                            if (drawable == null) {
                                throw AnonymousClass001.A0O();
                            }
                            arrayListA0u.add(new C45911zz(null, null, AbstractC45891zx.A00(drawable, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE), null, null, null, string, "CameraButton"));
                            C18P.A18(c1ye);
                            if (A01()) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.nativepagereply.core.tabtoolbarbuttons.composerbutton.ComposerButtonLoadingScreenImplementation", "getTabToolbarButtonModel");
                                ComposerButtonLoadingScreenImplementation composerButtonLoadingScreenImplementation = this.A02;
                                int iA022 = AbstractC93754aD.A0O().A02(EnumC34141dR.A2f);
                                Context context2 = composerButtonLoadingScreenImplementation.A00;
                                string = context2.getString(2132020566);
                                str = "contentDescription";
                                if (string != null) {
                                    Drawable drawable2 = context2.getDrawable(iA022);
                                    if (drawable2 == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    arrayListA0u.add(new C45911zz(null, null, AbstractC45891zx.A00(drawable2, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE), null, null, null, string, "ComposerButton"));
                                }
                            }
                            while (true) {
                                size = arrayListA0u.size();
                                i = this.A00;
                                i2 = i;
                                if (i == -1) {
                                    ?? A1N2 = AnonymousClass001.A1N(A00() ? 1 : 0);
                                    int i6 = A1N2;
                                    if (A01()) {
                                        i6 = A1N2 + 1;
                                    }
                                    this.A00 = i6;
                                    i2 = i6;
                                }
                                if (size < i2) {
                                    return arrayListA0u;
                                }
                                arrayListA0u.add(null);
                            }
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                } else {
                    if (A01()) {
                    }
                    while (true) {
                        size = arrayListA0u.size();
                        i = this.A00;
                        i2 = i;
                        if (i == -1) {
                        }
                        if (size < i2) {
                        }
                        arrayListA0u.add(null);
                    }
                }
                C2N6.A07(string, str);
                throw C0RU.createAndThrow();
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC89354Es
    public void Bur(View view, String str, String str2, int i) {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0B;
        c1ye.A05("messaging.navigation.home.tabs.tabtoolbarbutton.TabToolbarButtonInterfaceSpec", "onClick");
        try {
            if (!str.equals("CameraButton") || !A00()) {
                if (str.equals("ComposerButton") && A01()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.nativepagereply.core.tabtoolbarbuttons.composerbutton.ComposerButtonLoadingScreenImplementation", "onClick");
                }
            }
            atomicIntegerA15.getAndIncrement();
            c1ye.A04("messaging.nativepagereply.core.tabtoolbarbuttons.camerabutton.CameraButtonLoadingScreenImplementation", "onClick");
            C18P.A18(c1ye);
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC89354Es
    public void CA4(String str) {
        C18N.A19();
        C18Q.A0R(this.A0B);
    }

    @Override // p000X.InterfaceC89354Es
    public boolean CDO(String str) {
        C18N.A19();
        C18Q.A0S(this.A0B);
        return false;
    }

    @Override // p000X.InterfaceC89354Es
    public void CeT(C41681s6 c41681s6, String str, String str2, int i) {
        C18N.A19();
        C18Q.A0Q(this.A0B);
    }
}
