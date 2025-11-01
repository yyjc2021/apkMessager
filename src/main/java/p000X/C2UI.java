package p000X;

/* renamed from: X.2UI, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2UI implements InterfaceC89574Fu {
    public final CharSequence A00;

    public /* synthetic */ C2UI(CharSequence charSequence) {
        this.A00 = charSequence;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C2UI) && C24750yX.areEqual(this.A00, ((C2UI) obj).A00);
    }

    @Override // p000X.InterfaceC89574Fu
    public CharSequence getText() {
        return this.A00;
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        CharSequence charSequence = this.A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SimpleTextThreadSnippet(text=");
        return AnonymousClass001.A0a(charSequence, sbA0k);
    }
}
