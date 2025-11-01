package p000X;

import android.content.SharedPreferences;
import android.util.Base64;
import com.facebook.wearable.airshield.security.PublicKey;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.JrR */
/* loaded from: classes8.dex */
public final class C41905JrR {
    public static C41905JrR A03;
    public static C41905JrR A04;
    public static final Object A05 = AnonymousClass001.A0S();
    public final SharedPreferences A00;
    public final List A01;
    public final C0K4 A02;

    public C41905JrR(SharedPreferences sharedPreferences) {
        C24750yX.A0G(sharedPreferences, 1);
        this.A00 = sharedPreferences;
        this.A02 = AnonymousClass016.A01(new HZH(this, 19));
        this.A01 = AnonymousClass001.A0t();
    }

    private final void A00() {
        SharedPreferences.Editor editorEdit = this.A00.edit();
        C0K4 c0k4 = this.A02;
        SharedPreferences.Editor editorPutString = editorEdit.putString("acdc-constellation-manifest-file", Base64.encodeToString((byte[]) ((BTI) c0k4.getValue()).A01, 2));
        PublicKey publicKey = (PublicKey) ((BTI) c0k4.getValue()).A00;
        editorPutString.putString("acdc-constellation-manifest-authority-public-key", publicKey != null ? Base64.encodeToString(publicKey.serialize(), 2) : null).apply();
    }

    public final void A01() {
        C39705ItX.A00.mo0d("ManifestRecordStore", "Clearing manifest file");
        synchronized (A05) {
            A03(new byte[0]);
        }
    }

    public final void A02(PublicKey publicKey) {
        synchronized (A05) {
            ((BTI) this.A02.getValue()).A00 = publicKey;
            A00();
        }
    }

    public final void A03(byte[] bArr) {
        AbstractC42362K4q.A00(bArr).mo0d("ManifestRecordStore", AbstractC10760Rg.A0i("Storing manifest file ", " bytes", bArr.length));
        synchronized (A05) {
            C0K4 c0k4 = this.A02;
            ((BTI) c0k4.getValue()).A01 = bArr;
            A00();
            Iterator it = this.A01.iterator();
            while (it.hasNext()) {
                ((Function1) it.next()).invoke((byte[]) ((BTI) c0k4.getValue()).A01);
            }
        }
    }
}
