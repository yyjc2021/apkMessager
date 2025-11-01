package p000X;

import java.util.Collections;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TD8 {
    public static final TD8 A04;
    public TBM A00;
    public Sfo A01;
    public String A02;
    public List A03;

    static {
        List listUnmodifiableList = Collections.unmodifiableList(AnonymousClass001.A0t());
        TD8 td8 = new TD8();
        td8.A01 = null;
        td8.A03 = listUnmodifiableList;
        td8.A00 = null;
        td8.A02 = "";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A04 = td8;
    }
}
