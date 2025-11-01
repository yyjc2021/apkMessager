package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import java.util.Collections;

/* renamed from: X.7E8, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7E8 extends C44n {
    public C44n A00;
    public String A01;

    @Override // p000X.C44n
    public Iterable A00() {
        return AbstractC88604Ay.A02(this.A00.A00(), Collections.singleton(this.A01));
    }

    @Override // p000X.C44n
    public String A01() {
        return StringFormatUtil.formatStrLocaleSafe("WHEN %1$s THEN ?", this.A00.A01());
    }

    @Override // p000X.C44n
    public String[] A02() {
        throw C0RU.createAndThrow();
    }
}
