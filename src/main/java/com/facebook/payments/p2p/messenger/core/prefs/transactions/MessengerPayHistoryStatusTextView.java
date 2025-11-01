package com.facebook.payments.p2p.messenger.core.prefs.transactions;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.orca.R;
import com.facebook.resources.p103ui.FbTextView;
import p000X.C18960nH;
import p000X.EnumC46560MFn;

/* loaded from: classes8.dex */
public class MessengerPayHistoryStatusTextView extends FbTextView {
    public EnumC46560MFn A00;
    public static final int[] A03 = {R.attr._name_removed__res_0x7f040c83};
    public static final int[] A01 = {R.attr._name_removed__res_0x7f040c81};
    public static final int[] A02 = {R.attr._name_removed__res_0x7f040c82};

    public MessengerPayHistoryStatusTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] iArr;
        if (this.A00 == null) {
            return super.onCreateDrawableState(i);
        }
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        EnumC46560MFn enumC46560MFn = this.A00;
        int iOrdinal = enumC46560MFn.ordinal();
        if (iOrdinal == 0) {
            iArr = A03;
        } else if (iOrdinal == 1) {
            iArr = A01;
        } else {
            if (iOrdinal != 2) {
                C18960nH.A0C(MessengerPayHistoryStatusTextView.class, "Unknown MessengerPayHistoryStatusViewState %s found", enumC46560MFn);
                return iArrOnCreateDrawableState;
            }
            iArr = A02;
        }
        View.mergeDrawableStates(iArrOnCreateDrawableState, iArr);
        return iArrOnCreateDrawableState;
    }

    public MessengerPayHistoryStatusTextView(Context context) {
        super(context);
    }

    public MessengerPayHistoryStatusTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
