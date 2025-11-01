package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.channelinvite.suggestedgroupsomnipickercomponent.SuggestedGroupsOmnipickerComponentImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Cbk, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26333Cbk {
    public static SuggestedGroupsOmnipickerComponentImplementation A00(Context context, FbUserSession fbUserSession, C41681s6 c41681s6, CLR clr, ThreadKey threadKey, ThreadSummary threadSummary, MigColorScheme migColorScheme, ParcelableSecondaryData parcelableSecondaryData, ImmutableList immutableList, String str, String str2, String str3, String str4, int i) {
        C24750yX.A0G(context, 1);
        AbstractC22363AkO.A0u(2, str, str3, c41681s6, migColorScheme);
        C18O.A1Q(threadKey, 7, clr);
        C24750yX.A0G(threadSummary, 12);
        C24750yX.A0G(fbUserSession, 14);
        SuggestedGroupsOmnipickerComponentImplementation suggestedGroupsOmnipickerComponentImplementation = new SuggestedGroupsOmnipickerComponentImplementation();
        suggestedGroupsOmnipickerComponentImplementation.A01 = context;
        suggestedGroupsOmnipickerComponentImplementation.A0A = str;
        suggestedGroupsOmnipickerComponentImplementation.A0B = str2;
        suggestedGroupsOmnipickerComponentImplementation.A0D = str3;
        suggestedGroupsOmnipickerComponentImplementation.A03 = c41681s6;
        suggestedGroupsOmnipickerComponentImplementation.A07 = migColorScheme;
        suggestedGroupsOmnipickerComponentImplementation.A05 = threadKey;
        suggestedGroupsOmnipickerComponentImplementation.A09 = immutableList;
        suggestedGroupsOmnipickerComponentImplementation.A04 = clr;
        suggestedGroupsOmnipickerComponentImplementation.A08 = parcelableSecondaryData;
        suggestedGroupsOmnipickerComponentImplementation.A00 = i;
        suggestedGroupsOmnipickerComponentImplementation.A06 = threadSummary;
        suggestedGroupsOmnipickerComponentImplementation.A0C = str4;
        suggestedGroupsOmnipickerComponentImplementation.A02 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return suggestedGroupsOmnipickerComponentImplementation;
    }
}
