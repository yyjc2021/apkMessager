package p000X;

import java.util.Collections;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TCL {
    public static final TCL A02;
    public String A00;
    public List A01;

    static {
        List listUnmodifiableList = Collections.unmodifiableList(AnonymousClass001.A0t());
        TCL tcl = new TCL();
        tcl.A00 = "";
        tcl.A01 = listUnmodifiableList;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = tcl;
    }
}
