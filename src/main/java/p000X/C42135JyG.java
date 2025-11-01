package p000X;

import android.text.Editable;
import android.text.TextWatcher;
import com.facebook.fury.context.ReqContext;
import com.facebook.fury.context.ReqContextTypeResolver;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: X.JyG, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42135JyG implements TextWatcher {
    public WeakReference A00;

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C42018Jtu c42018Jtu = (C42018Jtu) this.A00.get();
        if (c42018Jtu != null) {
            ReqContext reqContextA04 = C03H.A04("ContentSearchController", ReqContextTypeResolver.resolveName("ui_components"));
            try {
                String string = editable.toString();
                if (c42018Jtu.A0U) {
                    ScheduledFuture scheduledFuture = c42018Jtu.A0Q;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                        c42018Jtu.A0Q = null;
                    }
                    String str = c42018Jtu.A0K;
                    boolean zEquals = string.trim().equals(str != null ? str.trim() : null);
                    if (!zEquals) {
                        C42018Jtu.A02(c42018Jtu);
                    }
                    if (AbstractC29281Ij.A09(string) || zEquals) {
                        C42018Jtu.A05(c42018Jtu, false, false);
                    } else {
                        c42018Jtu.A0Q = c42018Jtu.A0P.schedule(new KTD(c42018Jtu), 200L, TimeUnit.MILLISECONDS);
                    }
                }
                if (reqContextA04 != null) {
                    reqContextA04.close();
                }
            } catch (Throwable th) {
                if (reqContextA04 != null) {
                    try {
                        reqContextA04.close();
                        throw th;
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                        throw th;
                    }
                }
                throw th;
            }
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.A00.get();
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
