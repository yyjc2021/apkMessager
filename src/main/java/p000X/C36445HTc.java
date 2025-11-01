package p000X;

import android.graphics.drawable.Animatable;
import android.util.Log;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.HTc, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public class C36445HTc implements InterfaceC44586Kz6 {
    public final List A00 = AnonymousClass001.A0u(2);

    @NeverInline
    public C36445HTc() {
    }

    private synchronized void A00(String str, Throwable th) {
        Log.e("FdingControllerListener", str, th);
    }

    public synchronized void A01(InterfaceC44586Kz6 interfaceC44586Kz6) {
        this.A00.add(interfaceC44586Kz6);
    }

    @Override // p000X.InterfaceC44586Kz6
    public synchronized void C4d(String str, Throwable th) {
        List list = this.A00;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            try {
                InterfaceC44586Kz6 interfaceC44586Kz6 = (InterfaceC44586Kz6) list.get(i);
                if (interfaceC44586Kz6 != null) {
                    interfaceC44586Kz6.C4d(str, th);
                }
            } catch (Exception e) {
                A00("InternalListener exception in onFailure", e);
            }
        }
    }

    @Override // p000X.InterfaceC44586Kz6
    public synchronized void C5i(Animatable animatable, Object obj, String str) {
        List list = this.A00;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            try {
                InterfaceC44586Kz6 interfaceC44586Kz6 = (InterfaceC44586Kz6) list.get(i);
                if (interfaceC44586Kz6 != null) {
                    interfaceC44586Kz6.C5i(animatable, obj, str);
                }
            } catch (Exception e) {
                A00("InternalListener exception in onFinalImageSet", e);
            }
        }
    }

    @Override // p000X.InterfaceC44586Kz6
    public synchronized void C9t(String str, Throwable th) {
        List list = this.A00;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            try {
                InterfaceC44586Kz6 interfaceC44586Kz6 = (InterfaceC44586Kz6) list.get(i);
                if (interfaceC44586Kz6 != null) {
                    interfaceC44586Kz6.C9t(str, th);
                }
            } catch (Exception e) {
                A00("InternalListener exception in onIntermediateImageFailed", e);
            }
        }
    }

    @Override // p000X.InterfaceC44586Kz6
    public void C9v(String str, Object obj) {
        List list = this.A00;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            try {
                InterfaceC44586Kz6 interfaceC44586Kz6 = (InterfaceC44586Kz6) list.get(i);
                if (interfaceC44586Kz6 != null) {
                    interfaceC44586Kz6.C9v(str, obj);
                }
            } catch (Exception e) {
                A00("InternalListener exception in onIntermediateImageSet", e);
            }
        }
    }

    @Override // p000X.InterfaceC44586Kz6
    public synchronized void COm(String str) {
        List list = this.A00;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            try {
                InterfaceC44586Kz6 interfaceC44586Kz6 = (InterfaceC44586Kz6) list.get(i);
                if (interfaceC44586Kz6 != null) {
                    interfaceC44586Kz6.COm(str);
                }
            } catch (Exception e) {
                A00("InternalListener exception in onRelease", e);
            }
        }
    }

    @Override // p000X.InterfaceC44586Kz6
    public synchronized void CXT(String str, Object obj) {
        List list = this.A00;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            try {
                InterfaceC44586Kz6 interfaceC44586Kz6 = (InterfaceC44586Kz6) list.get(i);
                if (interfaceC44586Kz6 != null) {
                    interfaceC44586Kz6.CXT(str, obj);
                }
            } catch (Exception e) {
                A00("InternalListener exception in onSubmit", e);
            }
        }
    }
}
