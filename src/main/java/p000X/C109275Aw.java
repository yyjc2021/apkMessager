package p000X;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.google.common.base.Objects;

/* renamed from: X.5Aw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C109275Aw implements InterfaceC165347no {
    public Drawable A00;
    public Uri A01;
    public CharSequence A02;

    @Override // p000X.InterfaceC162277iT
    public boolean Bam(InterfaceC162277iT interfaceC162277iT) {
        if (interfaceC162277iT.getClass() != C109275Aw.class) {
            return false;
        }
        C109275Aw c109275Aw = (C109275Aw) interfaceC162277iT;
        return Objects.equal(this.A02, c109275Aw.A02) && Objects.equal(this.A01, c109275Aw.A01) && Objects.equal(this.A00, c109275Aw.A00);
    }
}
