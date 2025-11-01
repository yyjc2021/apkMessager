package p000X;

import android.content.SharedPreferences;
import android.util.Base64;
import com.facebook.wearable.airshield.security.PrivateKey;

/* renamed from: X.JmJ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41713JmJ {
    public static C41713JmJ A02;
    public static C41713JmJ A03;
    public static final Object A04 = AnonymousClass001.A0S();
    public SharedPreferences A00;
    public C0K4 A01;

    private final void A00() {
        synchronized (A04) {
            SharedPreferences.Editor editorEdit = this.A00.edit();
            PrivateKey privateKey = (PrivateKey) ((C22571Anq) this.A01.getValue()).A00;
            editorEdit.putString("acdc-app-private-key", privateKey != null ? Base64.encodeToString(privateKey.serialize(), 2) : null).apply();
        }
    }

    public final void A01() {
        synchronized (A04) {
            ((C22571Anq) this.A01.getValue()).A00 = null;
            A00();
        }
    }

    public final void A02(PrivateKey privateKey) {
        synchronized (A04) {
            ((C22571Anq) this.A01.getValue()).A00 = privateKey;
            A00();
        }
    }
}
