package com.facebook.messaging.reactions.plugins.interfaces.datahandlers;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionsCount;
import com.google.common.collect.ImmutableList;
import p000X.C0RU;
import p000X.C4G6;
import p000X.C4LH;
import p000X.C57335SlZ;
import p000X.C58397TCz;
import p000X.InterfaceC60072U6i;

/* loaded from: classes11.dex */
public abstract class ReactionsReactorsDataHandlerInterfaceSpec {
    public Capabilities capabilities;
    public Context context;
    public InterfaceC60072U6i dataFetchListener;
    public FbUserSession fbUserSession;
    public String loggedInUserId;
    public C58397TCz reactionsReactorsData;
    public C4LH reactionsToReactorsMultimap;
    public boolean shouldNotSortReactions;
    public ThreadCustomization threadCustomization;
    public ThreadKey threadKey;
    public ThreadSummary threadSummary;

    public ReactionsReactorsDataHandlerInterfaceSpec() {
        throw C0RU.createAndThrow();
    }

    public abstract void addReactor(C57335SlZ c57335SlZ, String str);

    public abstract Capabilities getCapabilities();

    public abstract Context getContext();

    public abstract InterfaceC60072U6i getDataFetchListener();

    public abstract FbUserSession getFbUserSession();

    public abstract String getLoggedInUserId();

    public abstract C58397TCz getReactionsReactorsData();

    public abstract boolean getShouldNotSortReactions();

    public abstract ImmutableList getSortedReactionTypesList();

    public abstract ThreadCustomization getThreadCustomization();

    public abstract ThreadKey getThreadKey();

    public abstract ThreadSummary getThreadSummary();

    public abstract void load();

    public abstract void removeReactor(C57335SlZ c57335SlZ, String str);

    public abstract void setCapabilities(Capabilities capabilities);

    public abstract void setContext(Context context);

    public abstract void setDataFetchListener(InterfaceC60072U6i interfaceC60072U6i);

    public abstract void setFbUserSession(FbUserSession fbUserSession);

    public abstract void setLoggedInUserId(String str);

    public abstract void setReactionsDataHandler(MessageReactionsCount messageReactionsCount, Capabilities capabilities, C4G6 c4g6);

    public abstract void setReactionsToUserKeysMultimap(C4G6 c4g6);

    public abstract void setShouldNotSortReactions(boolean z);

    public abstract void setThreadCustomization(ThreadCustomization threadCustomization);

    public abstract void setThreadCustomizationData(ThreadCustomization threadCustomization);

    public abstract void setThreadKey(ThreadKey threadKey);

    public abstract void setThreadSummary(ThreadSummary threadSummary);

    public abstract void setViewerRemovedReaction(boolean z);

    public abstract boolean shouldAddReactor(UserKey userKey, String str);

    public abstract boolean shouldFetchReactor(boolean z);
}
