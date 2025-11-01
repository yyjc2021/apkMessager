package p000X;

import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Cyd */
/* loaded from: classes6.dex */
public final class C27614Cyd {
    public CMS A00;
    public EnumC46568MFv A01;
    public CharSequence A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public WeakReference A07;
    public List A08;
    public List A09;
    public Function0 A0A;

    public final String A00() {
        String str = this.A06;
        if (str != null) {
            return str;
        }
        C24750yX.A0O("selectedPrivacyOption");
        throw C0RU.createAndThrow();
    }

    public final List A01() {
        List list = this.A09;
        if (list != null) {
            return list;
        }
        C24750yX.A0O("selectedPermissions");
        throw C0RU.createAndThrow();
    }
}
