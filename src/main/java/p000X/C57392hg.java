package p000X;

import android.net.Uri;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;

/* renamed from: X.2hg */
/* loaded from: classes2.dex */
public final class C57392hg extends AbstractC88894Cm {
    public C41681s6 A00;
    public C56852gf A01;
    public final BitSet A02;
    public final String[] A03;

    public C57392hg(C41681s6 c41681s6, C56852gf c56852gf) {
        super(c56852gf, c41681s6, 0, 0);
        this.A03 = new String[]{"colorScheme", "profileConfig"};
        BitSet bitSet = new BitSet(2);
        this.A02 = bitSet;
        this.A01 = c56852gf;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C56852gf A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 2);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }

    public void A2P(Uri uri) {
        if (uri != null) {
            C56852gf c56852gf = this.A01;
            List arrayList = c56852gf.A0D;
            if (arrayList == Collections.EMPTY_LIST) {
                arrayList = new ArrayList();
                c56852gf.A0D = arrayList;
            }
            arrayList.add(uri);
        }
    }

    public void A2Q(C53292Zf c53292Zf) {
        this.A01.A03 = c53292Zf;
        this.A02.set(1);
    }

    public void A2R(MigColorScheme migColorScheme) {
        this.A01.A08 = migColorScheme;
        this.A02.set(0);
    }

    public void A2S(List list) {
        if (list != null) {
            C56852gf c56852gf = this.A01;
            if (c56852gf.A0D.isEmpty()) {
                c56852gf.A0D = list;
            } else {
                c56852gf.A0D.addAll(list);
            }
        }
    }
}
