package p000X;

import com.facebook.messaging.groups.members.model.EmptyStateDecorImage;
import kotlin.jvm.functions.Function0;

/* renamed from: X.BVe, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23965BVe extends C0JW implements InterfaceC30040E6d {
    public final int A00;
    public final int A01;
    public final EmptyStateDecorImage A02;
    public final Integer A03;
    public final Function0 A04;

    public C23965BVe(EmptyStateDecorImage emptyStateDecorImage, Integer num, Function0 function0, int i, int i2) {
        this.A01 = i;
        this.A00 = i2;
        this.A03 = num;
        this.A04 = function0;
        this.A02 = emptyStateDecorImage;
        if (num != null && function0 == null) {
            throw C18N.A0k();
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C23965BVe) {
                C23965BVe c23965BVe = (C23965BVe) obj;
                if (this.A01 != c23965BVe.A01 || this.A00 != c23965BVe.A00 || !C24750yX.areEqual(this.A03, c23965BVe.A03) || !C24750yX.areEqual(this.A04, c23965BVe.A04) || !C24750yX.areEqual(this.A02, c23965BVe.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((this.A01 * 31) + this.A00) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A02)) * 31;
    }
}
