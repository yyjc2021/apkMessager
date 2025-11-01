package p000X;

import com.facebook.xapp.messaging.threadview.model.inlineentity.InlineEntityMetadata;

/* renamed from: X.7sw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C167687sw implements InterfaceC163087js {
    public static boolean A00(AbstractC187088rA abstractC187088rA) {
        InlineEntityMetadata inlineEntityMetadata;
        C24750yX.A0G(abstractC187088rA, 0);
        C6EC c6ec = (C6EC) abstractC187088rA.B09(C1296068l.A00);
        boolean z = (c6ec != null ? c6ec.A00 : 0) > 0;
        CharSequence charSequenceA00 = AbstractC170677xz.A00(abstractC187088rA);
        return charSequenceA00 != null && charSequenceA00.length() > 0 && !z && abstractC187088rA.B09(C1296768s.A00) == null && (inlineEntityMetadata = (InlineEntityMetadata) abstractC187088rA.B09(C130016Aa.A00)) != null && (inlineEntityMetadata.A00.isEmpty() ^ true);
    }

    @Override // p000X.InterfaceC163087js
    public /* bridge */ /* synthetic */ boolean BZW(InterfaceC164647mX interfaceC164647mX) {
        return A00((AbstractC187088rA) interfaceC164647mX);
    }
}
