package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.5Di, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C109915Di implements InterfaceC162297iV {
    public final ImmutableList A00;
    public final boolean A01;

    public C109915Di(ImmutableList immutableList, boolean z) {
        this.A00 = immutableList;
        this.A01 = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC162297iV
    public boolean Bao(InterfaceC162297iV interfaceC162297iV) {
        if (!C24750yX.areEqual(AbstractC93754aD.A0i(interfaceC162297iV), C109915Di.class)) {
            return false;
        }
        C24750yX.A0K(interfaceC162297iV, "null cannot be cast to non-null type com.facebook.messaging.search.lists.item.snippetlist.ListItemSnippetListSnippet");
        ImmutableList immutableList = this.A00;
        int size = immutableList.size();
        ImmutableList immutableList2 = ((C109915Di) interfaceC162297iV).A00;
        if (size != immutableList2.size()) {
            return false;
        }
        for (int i = 0; i < size; i++) {
            C152467Be c152467Be = (C152467Be) immutableList.get(i);
            C152467Be c152467Be2 = (C152467Be) immutableList2.get(i);
            if (!AbstractC152587Bu.A00(c152467Be.A00, c152467Be2.A00)) {
                return false;
            }
            C5CH c5ch = c152467Be.A01;
            C5CH c5ch2 = c152467Be2.A01;
            if (c5ch != c5ch2 && (c5ch == null || c5ch2 == null || c5ch.A00 != c5ch2.A00 || c5ch.A01 != c5ch2.A01 || c5ch.A02 != c5ch2.A02)) {
                return false;
            }
        }
        return true;
    }
}
