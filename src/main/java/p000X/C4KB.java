package p000X;

import android.content.Intent;
import android.content.res.Resources;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import java.util.Arrays;

/* renamed from: X.4KB, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4KB extends AbstractServiceC09550Lh implements InterfaceC058803j {
    public QuickPerformanceLogger A00;
    public final C273418w A03 = C273318u.A01(this, 65552);
    public final C273418w A01 = C273518x.A00(65727);
    public final C273418w A02 = C273518x.A00(131091);
    public final AnonymousClass071 A04 = new AnonymousClass071();

    /* JADX WARN: Removed duplicated region for block: B:16:0x0070 A[Catch: all -> 0x009a, TryCatch #2 {all -> 0x009a, blocks: (B:7:0x001e, B:9:0x0026, B:11:0x003b, B:12:0x004a, B:14:0x0050, B:17:0x0073, B:19:0x0089, B:25:0x0096, B:26:0x0099, B:16:0x0070, B:18:0x0085, B:23:0x0094), top: B:34:0x001e, inners: #0, #1, #3 }] */
    @Override // p000X.AbstractServiceC09550Lh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A0w(Intent intent, int i, int i2) {
        InterfaceC90984Mo interfaceC90984MoCjs;
        QuickPerformanceLogger quickPerformanceLogger = this.A00;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerPoint(43712514, "do-start-command");
        }
        C02M.A07("FbService[%s].doStartCommand", getClass().getSimpleName(), -184829448);
        if (intent != null) {
            try {
                if (intent.hasExtra("overridden_viewer_context")) {
                    C0M4 c0m4 = this.A02.A00;
                    if (C18N.A1X((InterfaceC90164Io) c0m4.get(), 36318612822177783L)) {
                        C061604x c061604x = new C061604x();
                        c061604x.A01 = AbstractC061404v.A00();
                        try {
                            C061704y.A00(this, intent, null, c061604x.A00());
                        } catch (SecurityException e) {
                            C273418w.A06(this.A01).CqN(EnumC16870jG.LOGGING, "security", "Untrusted Caller App detected in FbService", e);
                            if (C18N.A1X((InterfaceC90164Io) c0m4.get(), 36318612822243320L)) {
                            }
                            int iA11 = A11(intent, i, i2);
                            interfaceC90984MoCjs.close();
                            C02M.A00(1480735786);
                            return iA11;
                        }
                    }
                    interfaceC90984MoCjs = ((InterfaceC90234Iy) C273418w.A0D(this.A03)).Cjs((ViewerContext) intent.getParcelableExtra("overridden_viewer_context"));
                } else {
                    interfaceC90984MoCjs = InterfaceC90984Mo.A01;
                }
            } catch (Throwable th) {
                C02M.A00(949757169);
                throw th;
            }
        }
        try {
            int iA112 = A11(intent, i, i2);
            interfaceC90984MoCjs.close();
            C02M.A00(1480735786);
            return iA112;
        } finally {
        }
    }

    @Override // p000X.AbstractServiceC09550Lh
    public void A0x() {
        QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
        this.A00 = qPLInstance;
        if (qPLInstance != null) {
            qPLInstance.markerStart(43712514, "class-name", getClass().getSimpleName());
        }
        QuickPerformanceLogger quickPerformanceLogger = this.A00;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerPoint(43712514, "do-create");
        }
        C02M.A07("FbService[%s].doCreate", getClass().getSimpleName(), 458237556);
        try {
            A12();
            C02M.A00(613210848);
        } catch (Throwable th) {
            C02M.A00(1500442934);
            throw th;
        }
    }

    @Override // p000X.AbstractServiceC09550Lh
    public void A0y() {
        A13();
        QuickPerformanceLogger quickPerformanceLogger = this.A00;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerEnd(43712514, (short) 2);
        }
    }

    @Override // p000X.AbstractServiceC09550Lh
    public void A0z(String str, Object... objArr) {
        C273418w.A06(this.A01).DBS("FbService", StringFormatUtil.formatStrLocaleSafe(str, Arrays.copyOf(objArr, 1)), new Throwable());
    }

    public int A11(Intent intent, int i, int i2) {
        int iA04 = C0DX.A04(-187472485);
        int iA0w = super.A0w(intent, i, i2);
        C0DX.A0A(1735465075, iA04);
        return iA0w;
    }

    public void A12() {
        int iA04 = C0DX.A04(1183151674);
        super.A0x();
        C0DX.A0A(-1357109961, iA04);
    }

    public void A13() {
        int iA04 = C0DX.A04(-237846158);
        super.A0y();
        C0DX.A0A(1185030550, iA04);
    }

    @Override // p000X.InterfaceC058803j
    public Object B80(Object obj) {
        C24750yX.A0G(obj, 0);
        return this.A04.A00(obj);
    }

    @Override // p000X.InterfaceC058803j
    public void D3i(Object obj, Object obj2) {
        C24750yX.A0G(obj, 0);
        C24750yX.A0G(obj2, 1);
        this.A04.A01(obj, obj2);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        Resources resources = getApplicationContext().getResources();
        C24750yX.A0C(resources);
        return resources;
    }
}
