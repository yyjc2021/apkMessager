package p000X;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.google.common.base.Objects;

/* renamed from: X.5C7, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5C7 implements InterfaceC165347no {
    public Drawable A00;
    public Uri A01;

    @Override // p000X.InterfaceC162277iT
    public boolean Bam(InterfaceC162277iT interfaceC162277iT) {
        if (interfaceC162277iT.getClass() != C5C7.class) {
            return false;
        }
        C5C7 c5c7 = (C5C7) interfaceC162277iT;
        return Objects.equal(this.A01, c5c7.A01) && Objects.equal(this.A00, c5c7.A00);
    }
}
