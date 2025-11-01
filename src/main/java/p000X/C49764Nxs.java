package p000X;

import android.content.res.Resources;
import com.facebook.inject.FbInjector;

/* renamed from: X.Nxs, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49764Nxs implements InterfaceC50522OWq {
    public final Resources A00 = FbInjector.A00().getResources();

    @Override // p000X.InterfaceC50522OWq
    public String Amg(OUY ouy) {
        return this.A00.getString(2132019805);
    }

    @Override // p000X.InterfaceC50522OWq
    public boolean BYP(OUY ouy) {
        String strTrim;
        int length;
        String strAtM = ouy.AtM();
        return strAtM != null && (strTrim = strAtM.trim()) != null && (length = strTrim.length()) >= 2 && length <= 45 && strTrim.matches("^[\\u0014-\\u007E]*$");
    }
}
