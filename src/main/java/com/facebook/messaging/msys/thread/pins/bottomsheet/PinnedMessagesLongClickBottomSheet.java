package com.facebook.messaging.msys.thread.pins.bottomsheet;

import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import p000X.AbstractC272018e;
import p000X.AnonymousClass001;
import p000X.C27576Cxu;

/* loaded from: classes6.dex */
public final class PinnedMessagesLongClickBottomSheet extends MigBottomSheetDialogFragment {
    public static final void A06(PinnedMessagesLongClickBottomSheet pinnedMessagesLongClickBottomSheet) {
        String string = pinnedMessagesLongClickBottomSheet.requireArguments().getString("ARG_MESSAGE_ID");
        if (string == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Parcelable parcelable = pinnedMessagesLongClickBottomSheet.requireArguments().getParcelable("ARG_THREAD_KEY");
        if (parcelable == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ((C27576Cxu) AbstractC272018e.A05(82348)).A01(pinnedMessagesLongClickBottomSheet.fbUserSession, (ThreadKey) parcelable, string);
        pinnedMessagesLongClickBottomSheet.A0z();
    }
}
