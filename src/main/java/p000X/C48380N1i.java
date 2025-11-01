package p000X;

import com.google.common.collect.ImmutableList;
import java.io.IOException;

/* renamed from: X.N1i, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48380N1i {
    public final C0NH A00;
    public final C47P A01;

    public C48380N1i() {
        C47P c47pA0r = AbstractC44812L6r.A0r();
        C0NH c0nhA0D = C18O.A0D();
        this.A01 = c47pA0r;
        this.A00 = c0nhA0D;
    }

    public ImmutableList A00(String str) {
        C02M.A05("deserializeMemoImages", 1206160063);
        if (str == null) {
            return null;
        }
        try {
            try {
                ImmutableList immutableList = (ImmutableList) this.A01.A0N(new M3C(this), str);
                C02M.A00(-1674648836);
                return immutableList;
            } catch (IOException unused) {
                this.A00.DBI("DbMemoImagesSerialization", "IO Exception when reading Theme from JSON string.");
                C02M.A00(1379800935);
                return null;
            }
        } catch (Throwable th) {
            C02M.A00(294415376);
            throw th;
        }
    }

    public String A01(ImmutableList immutableList) {
        C02M.A05("serializeMemoImages", -1357380578);
        try {
            if (immutableList == null) {
                return null;
            }
            try {
                String strA0T = this.A01.A0T(immutableList);
                C02M.A00(1122894180);
                return strA0T;
            } catch (AbstractC79203mA e) {
                throw new IllegalArgumentException(e);
            }
        } catch (Throwable th) {
            C02M.A00(692560365);
            throw th;
        }
    }
}
