package p000X;

import com.facebook.stash.core.FileStash;
import java.util.HashMap;

/* renamed from: X.2Tc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C52232Tc extends AbstractC89994Hs {
    public final C2SU A00;
    public final FileStash A01;

    public C52232Tc(FileStash fileStash, C2SU c2su) {
        super(fileStash);
        this.A01 = fileStash;
        this.A00 = c2su;
    }

    @Override // p000X.AbstractC89994Hs
    public boolean A07(String str) {
        this.A00.A00.Co2(str);
        if (!super.A00) {
            return this.A01.remove(str);
        }
        FileStash fileStash = this.A01;
        C24750yX.A0K(fileStash, AbstractC76793hO.A00(197));
        return ((AbstractC89994Hs) fileStash).A07(str);
    }

    @Override // p000X.AbstractC89994Hs
    public boolean A08(String str, int i) {
        this.A00.A00.Co2(str);
        if (!super.A00) {
            return this.A01.remove(str, i);
        }
        FileStash fileStash = this.A01;
        C24750yX.A0K(fileStash, AbstractC76793hO.A00(197));
        return ((AbstractC89994Hs) fileStash).A08(str, i);
    }

    @Override // p000X.AbstractC89994Hs, com.facebook.stash.core.Stash
    public boolean remove(String str) {
        C24750yX.A0G(str, 0);
        this.A00.A00.Co2(str);
        return this.A01.remove(str);
    }

    @Override // p000X.AbstractC89994Hs, com.facebook.stash.core.Stash
    public boolean removeAll() {
        C38191l2 c38191l2 = (C38191l2) this.A00.A00;
        C38191l2.A00(c38191l2);
        HashMap map = c38191l2.A02;
        synchronized (map) {
            map.clear();
            c38191l2.A00 = true;
        }
        C38191l2.A01(c38191l2);
        return this.A01.removeAll();
    }

    @Override // p000X.AbstractC89994Hs, com.facebook.stash.core.Stash
    public boolean remove(String str, int i) {
        C24750yX.A0G(str, 0);
        this.A00.A00.Co2(str);
        return this.A01.remove(str, i);
    }
}
