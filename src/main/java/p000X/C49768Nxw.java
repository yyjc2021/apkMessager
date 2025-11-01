package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.inject.FbInjector;
import com.google.common.base.Preconditions;
import com.google.common.base.Splitter;
import java.util.Calendar;

/* renamed from: X.Nxw */
/* loaded from: classes9.dex */
public final class C49768Nxw implements InterfaceC50522OWq {
    public final Resources A00;
    public final InterfaceC17960lN A01;
    public final Calendar A02;

    public C49768Nxw() {
        InterfaceC17960lN interfaceC17960lNA09 = ECH.A09();
        Context contextA00 = FbInjector.A00();
        this.A01 = interfaceC17960lNA09;
        this.A02 = Calendar.getInstance();
        this.A00 = contextA00.getResources();
    }

    @Override // p000X.InterfaceC50522OWq
    public String Amg(OUY ouy) {
        return this.A00.getString(2132017992);
    }

    @Override // p000X.InterfaceC50522OWq
    public boolean BYP(OUY ouy) {
        String strAtM = ouy.AtM();
        if (AbstractC29281Ij.A0A(strAtM) || !strAtM.matches("\\d{2}\\/\\d{2}")) {
            return false;
        }
        long jNow = this.A01.now();
        Splitter.C04045 c04045 = new Splitter.C04045(Splitter.m409on("/"), strAtM);
        Object objA07 = AbstractC53412Zr.A07(c04045, 0);
        Object objA072 = AbstractC53412Zr.A07(c04045, 1);
        Preconditions.checkNotNull(objA07);
        int i = Integer.parseInt((String) objA07);
        Preconditions.checkNotNull(objA072);
        int i2 = Integer.parseInt((String) objA072);
        int i3 = i - 1;
        if (i3 < 0 || i3 > 11) {
            return false;
        }
        Calendar calendar = this.A02;
        calendar.setTimeInMillis(jNow);
        int i4 = calendar.get(1) - 2000;
        return i2 > i4 || (i2 == i4 && i3 >= calendar.get(2));
    }
}
