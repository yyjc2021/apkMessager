package p000X;

/* renamed from: X.6BB, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6BB implements C6BA {
    public final boolean A00;

    public C6BB(boolean z) {
        this.A00 = z;
    }

    @Override // p000X.C6BA
    public String AMf(CharSequence charSequence) {
        if (this.A00 && charSequence.length() >= 7) {
            int i = 0;
            while (charSequence.charAt(i) == "\ue045\ue0bd\ue166#\ue045\ue0bd\ue166".charAt(i) && (i = i + 1) < 7) {
            }
        }
        return charSequence.toString();
    }
}
