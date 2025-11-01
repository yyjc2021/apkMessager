package p000X;

import android.view.View;
import com.facebook.messaging.composer.triggers.mentions.MentionsSearchResultsView;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.google.common.base.Preconditions;

/* renamed from: X.6cf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C137676cf implements InterfaceC76003eL {
    public final /* synthetic */ C137606cY A00;

    public C137676cf(C137606cY c137606cY) {
        this.A00 = c137606cY;
    }

    @Override // p000X.InterfaceC76003eL
    public /* bridge */ /* synthetic */ void C98(View view) {
        MentionsSearchResultsView mentionsSearchResultsView = (MentionsSearchResultsView) view;
        ThreadViewColorScheme threadViewColorScheme = this.A00.A0I;
        C37509Hs4 c37509Hs4 = mentionsSearchResultsView.A00;
        if (c37509Hs4 == null) {
            Preconditions.checkNotNull(c37509Hs4);
            throw C0RU.createAndThrow();
        }
        c37509Hs4.A07 = threadViewColorScheme;
        c37509Hs4.A07();
        C40611JLc c40611JLc = new C40611JLc(this);
        C37509Hs4 c37509Hs42 = mentionsSearchResultsView.A00;
        Preconditions.checkNotNull(c37509Hs42);
        c37509Hs42.A06 = c40611JLc;
    }
}
