package p000X;

import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.results.DataFetchDisposition;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.groups.create.model.CreateCustomizableGroupParams;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attachment.EphemeralMediaData;
import com.facebook.messaging.model.attachment.EphemeralMediaState;
import com.facebook.messaging.model.folders.FolderCounts;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessageDraft;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCriteria;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.model.threads.ThreadUpdate;
import com.facebook.messaging.model.threads.ThreadsCollection;
import com.facebook.messaging.service.model.CreateLocalAdminMessageParams;
import com.facebook.messaging.service.model.DeleteMessagesResult;
import com.facebook.messaging.service.model.DeleteThreadsParams;
import com.facebook.messaging.service.model.EditDisplayNameResult;
import com.facebook.messaging.service.model.EditPasswordResult;
import com.facebook.messaging.service.model.EditUsernameResult;
import com.facebook.messaging.service.model.FetchMessagesContextResult;
import com.facebook.messaging.service.model.FetchMoreMessagesParams;
import com.facebook.messaging.service.model.FetchMoreMessagesResult;
import com.facebook.messaging.service.model.FetchMoreRecentMessagesParams;
import com.facebook.messaging.service.model.FetchMoreRecentMessagesResult;
import com.facebook.messaging.service.model.FetchMoreThreadsParams;
import com.facebook.messaging.service.model.FetchMoreThreadsResult;
import com.facebook.messaging.service.model.FetchThreadByParticipantsResult;
import com.facebook.messaging.service.model.FetchThreadKeyByParticipantsParams;
import com.facebook.messaging.service.model.FetchThreadListParams;
import com.facebook.messaging.service.model.FetchThreadListResult;
import com.facebook.messaging.service.model.FetchThreadParams;
import com.facebook.messaging.service.model.FetchThreadResult;
import com.facebook.messaging.service.model.FetchUnreadMessageParams;
import com.facebook.messaging.service.model.FetchUnreadMessageResult;
import com.facebook.messaging.service.model.MarkFolderSeenResult;
import com.facebook.messaging.service.model.MarkThreadFields;
import com.facebook.messaging.service.model.MarkThreadsParams;
import com.facebook.messaging.service.model.SaveDraftParams;
import com.facebook.messaging.service.model.SendMessageByRecipientsParams;
import com.facebook.messaging.service.model.UpdateFolderCountsParams;
import com.facebook.messaging.service.model.UpdateFolderCountsResult;
import com.facebook.messaging.service.model.UpdateVanishingModePairedTimestampResult;
import com.facebook.messaging.service.model.virtualfolders.FetchMoreVirtualFolderThreadsParams;
import com.facebook.messaging.service.model.virtualfolders.FetchVirtualFolderThreadsParams;
import com.facebook.messaging.service.model.virtualfolders.FetchVirtualFolderThreadsResult;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.user.model.UserFbidIdentifier;
import com.facebook.user.model.UserKey;
import com.google.common.base.Preconditions;
import com.google.common.collect.AbstractMapBasedMultimap;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.F3h */
/* loaded from: classes7.dex */
public final class C32167F3h extends AbstractC32168F3i {
    public Context A00;
    public FbUserSession A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public C0M4 A0B;
    public C0M4 A0C;
    public C0M4 A0D;
    public EnumC101064nk A0E;
    public C101074nl A0F;
    public GQd A0G;

    public static H97 A00(CallerContext callerContext, C32167F3h c32167F3h) {
        return ((InterfaceC36387HQm) C1C7.A04(c32167F3h.A01, c32167F3h.A0E != EnumC101064nk.FACEBOOK ? 100330 : 98369)).Ben(callerContext);
    }

    private OperationResult A01(C4G0 c4g0, C1NL c1nl) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        H97 h97A04 = AbstractC32168F3i.A04(c1nl, this);
        try {
            OperationResult operationResultBQf = c4g0.BQf(c1nl);
            FetchThreadListResult fetchThreadListResult = (FetchThreadListResult) operationResultBQf.A0A();
            if (fetchThreadListResult != null) {
                AbstractC32168F3i.A05(this).A0D(fetchThreadListResult.A0A);
            }
            h97A04.close();
            return operationResultBQf;
        } catch (Throwable th) {
            try {
                h97A04.close();
                throw th;
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                throw th;
            }
        }
    }

    private OperationResult A02(C4G0 c4g0, C1NL c1nl) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ImmutableList immutableList;
        H97 h97A04 = AbstractC32168F3i.A04(c1nl, this);
        try {
            OperationResult operationResultBQf = c4g0.BQf(c1nl);
            FetchMoreThreadsResult fetchMoreThreadsResult = (FetchMoreThreadsResult) operationResultBQf.A0A();
            if (fetchMoreThreadsResult != null && (immutableList = fetchMoreThreadsResult.A06) != null) {
                AbstractC32168F3i.A05(this).A0D(immutableList);
            }
            h97A04.close();
            return operationResultBQf;
        } catch (Throwable th) {
            try {
                h97A04.close();
                throw th;
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                throw th;
            }
        }
    }

    public static FetchThreadListParams A03(EnumC28211Dd enumC28211Dd, EnumC28011By enumC28011By, ThreadKey threadKey, FetchThreadListParams fetchThreadListParams) {
        ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36595213011192474L);
        EnumC28201Db enumC28201Db = fetchThreadListParams.A05;
        Integer num = fetchThreadListParams.A08;
        int iMax = Math.max(1, fetchThreadListParams.A00);
        int i = fetchThreadListParams.A01;
        String str = fetchThreadListParams.A09;
        return new FetchThreadListParams(enumC28211Dd, fetchThreadListParams.A03, enumC28011By, enumC28201Db, threadKey, fetchThreadListParams.A07, num, str, iMax, i);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0A(C4G0 c4g0, C1NL c1nl) {
        return c4g0.BQf(c1nl);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0B(C4G0 c4g0, C1NL c1nl) {
        return c4g0.BQf(c1nl);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0C(C4G0 c4g0, C1NL c1nl) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        H97 h97A04 = AbstractC32168F3i.A04(c1nl, this);
        try {
            OperationResult operationResultBQf = c4g0.BQf(c1nl);
            FetchThreadResult fetchThreadResult = (FetchThreadResult) operationResultBQf.A0A();
            if (fetchThreadResult != null && fetchThreadResult.A05 != null) {
                C101144ns c101144nsA05 = AbstractC32168F3i.A05(this);
                c101144nsA05.A03(EnumC28011By.A0M, ImmutableList.m411of((Object) ThreadKey.A0H(((CreateCustomizableGroupParams) c1nl.A00.getParcelable(C18M.A00(133))).A00)));
                c101144nsA05.A09(fetchThreadResult);
            }
            h97A04.close();
            return operationResultBQf;
        } catch (Throwable th) {
            try {
                h97A04.close();
                throw th;
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0023  */
    @Override // p000X.AbstractC89044Df
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public OperationResult A0D(C4G0 c4g0, C1NL c1nl) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Message message;
        boolean z;
        Bundle bundle = c1nl.A00;
        String strA00 = C18M.A00(1191);
        CreateLocalAdminMessageParams createLocalAdminMessageParams = (CreateLocalAdminMessageParams) bundle.getParcelable(strA00);
        if (createLocalAdminMessageParams == null || (message = createLocalAdminMessageParams.A00) == null) {
            return new OperationResult(AnonymousClass001.A0R("adminMessage is null"));
        }
        CreateLocalAdminMessageParams createLocalAdminMessageParams2 = (CreateLocalAdminMessageParams) bundle.getParcelable(strA00);
        if (createLocalAdminMessageParams2 != null) {
            z = createLocalAdminMessageParams2.A00 != null;
        }
        Preconditions.checkArgument(z);
        Message message2 = createLocalAdminMessageParams2.A00;
        ThreadKey threadKey = message2.A0V;
        FetchThreadParams fetchThreadParams = new FetchThreadParams(EnumC28211Dd.A05, null, ThreadCriteria.A02.A00(threadKey), null, 20, 0L, false, false, false, false, false);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("fetchThreadParams", fetchThreadParams);
        String str = c1nl.A05;
        C30261Mx c30261Mx = c1nl.A04;
        CallerContext callerContext = c1nl.A02;
        FbUserSession fbUserSession = c1nl.A01;
        C30281Mz c30281Mz = c1nl.A03;
        OperationResult operationResultA0Z = A0Z(c4g0, new C1NL(bundleA0G, fbUserSession, callerContext, c30281Mz, c30261Mx, str, "fetch_thread"));
        if (operationResultA0Z.success && createLocalAdminMessageParams2.A01 && ((FetchThreadResult) operationResultA0Z.A09()).A05 == null) {
            List listSingletonList = Collections.singletonList(new UserFbidIdentifier(Long.toString(threadKey.A02)));
            SendMessageByRecipientsParams sendMessageByRecipientsParams = new SendMessageByRecipientsParams();
            sendMessageByRecipientsParams.A02 = null;
            sendMessageByRecipientsParams.A00 = message2;
            sendMessageByRecipientsParams.A01 = ImmutableList.copyOf((Collection) listSingletonList);
            Bundle bundleA07 = ECG.A07();
            bundleA07.putParcelable(C18M.A00(1192), sendMessageByRecipientsParams);
            operationResultA0Z = c4g0.BQf(new C1NL(bundleA07, fbUserSession, callerContext, c30281Mz, c30261Mx, str, "create_thread"));
            AbstractC32168F3i.A05(this).A09((FetchThreadResult) operationResultA0Z.A0A());
        }
        if (!operationResultA0Z.success) {
            return operationResultA0Z;
        }
        if (((FetchThreadResult) operationResultA0Z.A09()).A05 == null) {
            return OperationResult.A03(EnumC37701k2.OTHER, "empty thread");
        }
        OperationResult operationResultBQf = c4g0.BQf(c1nl);
        this.A0F.A0Z(message, null, C34041G1k.A02, -1L);
        ECF.A0e(this.A07).A09(this.A01, message.A0V, "CacheServiceHandler.handleCreateLocalAdminMessage");
        return operationResultBQf;
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0E(C4G0 c4g0, C1NL c1nl) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        H97 h97A04 = AbstractC32168F3i.A04(c1nl, this);
        try {
            AbstractC32168F3i.A05(this).A07((ThreadUpdate) c1nl.A00.getParcelable("threadUpdate"), 0, false, false);
            OperationResult operationResultBQf = c4g0.BQf(c1nl);
            h97A04.close();
            return operationResultBQf;
        } catch (Throwable th) {
            try {
                h97A04.close();
                throw th;
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                throw th;
            }
        }
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0F(C4G0 c4g0, C1NL c1nl) {
        return c4g0.BQf(c1nl);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0G(C4G0 c4g0, C1NL c1nl) throws FQP, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            H97 h97A00 = A00(c1nl.A02, this);
            try {
                OperationResult operationResultBQf = c4g0.BQf(c1nl);
                AbstractC32168F3i.A05(this).A09((FetchThreadResult) operationResultBQf.A0A());
                h97A00.close();
                return operationResultBQf;
            } finally {
            }
        } catch (FQP e) {
            if (e.failedMessage.A0V != null) {
                C101144ns c101144nsA05 = AbstractC32168F3i.A05(this);
                c101144nsA05.A03.A0a(e.failedMessage, true);
            }
            throw e;
        }
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0H(C4G0 c4g0, C1NL c1nl) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ThreadSummary threadSummaryBJ9;
        H97 h97A04 = AbstractC32168F3i.A04(c1nl, this);
        try {
            OperationResult operationResultBQf = c4g0.BQf(c1nl);
            DeleteMessagesResult deleteMessagesResult = (DeleteMessagesResult) operationResultBQf.A0A();
            ThreadKey threadKey = deleteMessagesResult.A00;
            if (threadKey != null && (threadSummaryBJ9 = this.A0F.BJ9(threadKey)) != null) {
                C101144ns c101144nsA05 = AbstractC32168F3i.A05(this);
                EnumC28011By enumC28011By = threadSummaryBJ9.A0c;
                c101144nsA05.A02(enumC28011By, deleteMessagesResult);
                C0M4 c0m4 = this.A07;
                C1OF c1ofA0e = ECF.A0e(c0m4);
                FbUserSession fbUserSession = this.A01;
                c1ofA0e.A0K(threadKey, "CacheServiceHandler.handleDeleteMessages", deleteMessagesResult.A03, deleteMessagesResult.A02.values());
                if (!deleteMessagesResult.A05) {
                    ECF.A0e(c0m4).A09(fbUserSession, threadKey, "CacheServiceHandler.handleDeleteMessages");
                }
                if (enumC28011By == EnumC28011By.A0Q) {
                    ECF.A0e(c0m4).A06();
                }
            }
            h97A04.close();
            return operationResultBQf;
        } catch (Throwable th) {
            try {
                h97A04.close();
                throw th;
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                throw th;
            }
        }
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0I(C4G0 c4g0, C1NL c1nl) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        DeleteThreadsParams deleteThreadsParams = (DeleteThreadsParams) c1nl.A00.getParcelable("deleteThreadsParams");
        H97 h97A04 = AbstractC32168F3i.A04(c1nl, this);
        try {
            OperationResult operationResultBQf = c4g0.BQf(c1nl);
            C0M4 c0m4 = this.A02;
            C101144ns c101144nsA0g = ECF.A0g(c0m4);
            EnumC28011By enumC28011By = EnumC28011By.A0M;
            ImmutableList immutableList = deleteThreadsParams.A00;
            c101144nsA0g.A03(enumC28011By, immutableList);
            ECF.A0g(c0m4).A03(EnumC28011By.A0V, immutableList);
            ECF.A0e(this.A07).A0N(false);
            h97A04.close();
            return operationResultBQf;
        } catch (Throwable th) {
            try {
                h97A04.close();
                throw th;
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                throw th;
            }
        }
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0J(C4G0 c4g0, C1NL c1nl) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        H97 h97A04 = AbstractC32168F3i.A04(c1nl, this);
        try {
            OperationResult operationResultBQf = c4g0.BQf(c1nl);
            EditDisplayNameResult editDisplayNameResult = (EditDisplayNameResult) operationResultBQf.A0A();
            User userA0h = ECH.A0h();
            if (editDisplayNameResult != null) {
                C1CP c1cpA0j = ECH.A0j(userA0h);
                c1cpA0j.A0S = new Name(editDisplayNameResult.A00, editDisplayNameResult.A01, null);
                User userA11 = ECF.A11(c1cpA0j);
                ((C44T) this.A06.get()).Ctl(userA11);
                AbstractC32168F3i.A05(this).A0D(ImmutableList.m411of((Object) userA11));
                ((C2NI) this.A0B.get()).A00(userA11.A0n);
            }
            h97A04.close();
            return operationResultBQf;
        } catch (Throwable th) {
            try {
                h97A04.close();
                throw th;
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                throw th;
            }
        }
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0K(C4G0 c4g0, C1NL c1nl) {
        OperationResult operationResultBQf = c4g0.BQf(c1nl);
        EditPasswordResult editPasswordResult = (EditPasswordResult) operationResultBQf.A0A();
        User userA0h = ECH.A0h();
        if (editPasswordResult != null) {
            C1CP c1cpA0j = ECH.A0j(userA0h);
            c1cpA0j.A2O = editPasswordResult.A00;
            User userA11 = ECF.A11(c1cpA0j);
            ((C44T) this.A06.get()).Ctl(userA11);
            AbstractC32168F3i.A05(this).A0D(ImmutableList.m411of((Object) userA11));
            ((C2NI) this.A0B.get()).A01(userA11.A0n);
        }
        return operationResultBQf;
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0L(C4G0 c4g0, C1NL c1nl) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        H97 h97A04 = AbstractC32168F3i.A04(c1nl, this);
        try {
            OperationResult operationResultBQf = c4g0.BQf(c1nl);
            EditUsernameResult editUsernameResult = (EditUsernameResult) operationResultBQf.A0A();
            User userA0h = ECH.A0h();
            if (editUsernameResult != null) {
                C1CP c1cpA0j = ECH.A0j(userA0h);
                c1cpA0j.A1O = editUsernameResult.A00;
                User userA11 = ECF.A11(c1cpA0j);
                ((C44T) this.A06.get()).Ctl(userA11);
                AbstractC32168F3i.A05(this).A0D(ImmutableList.m411of((Object) userA11));
                ((C2NI) this.A0B.get()).A01(userA11.A0n);
            }
            h97A04.close();
            return operationResultBQf;
        } catch (Throwable th) {
            try {
                h97A04.close();
                throw th;
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                throw th;
            }
        }
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0M(C4G0 c4g0, C1NL c1nl) {
        FetchThreadParams fetchThreadParams = (FetchThreadParams) C1NY.A00(c1nl, "fetchThreadParams");
        FetchThreadResult fetchThreadResultA05 = this.A0G.A05(c1nl);
        if (FetchThreadResult.A00(fetchThreadParams, fetchThreadResultA05) || fetchThreadResultA05 == null) {
            return c4g0.BQf(c1nl);
        }
        OperationResult operationResultA05 = OperationResult.A05(fetchThreadResultA05);
        Bundle bundle = operationResultA05.resultDataBundle;
        if (bundle != null) {
            bundle.putString(Property.SYMBOL_Z_ORDER_SOURCE, "cache");
        }
        return operationResultA05;
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0N(C4G0 c4g0, C1NL c1nl) {
        return A01(c4g0, c1nl);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0O(C4G0 c4g0, C1NL c1nl) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        H97 h97A04 = AbstractC32168F3i.A04(c1nl, this);
        try {
            OperationResult operationResultBQf = c4g0.BQf(c1nl);
            FetchMessagesContextResult fetchMessagesContextResult = (FetchMessagesContextResult) operationResultBQf.A09();
            C101074nl c101074nl = AbstractC32168F3i.A05(this).A03;
            C101074nl.A0I(c101074nl.A0B, c101074nl, fetchMessagesContextResult.A02, true);
            h97A04.close();
            return operationResultBQf;
        } catch (Throwable th) {
            try {
                h97A04.close();
                throw th;
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                throw th;
            }
        }
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0P(C4G0 c4g0, C1NL c1nl) {
        return A02(c4g0, c1nl);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0052  */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v14, types: [X.4nn] */
    /* JADX WARN: Type inference failed for: r1v16, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v18, types: [com.google.common.collect.ImmutableList] */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.facebook.messaging.service.model.FetchMoreThreadsResult] */
    /* JADX WARN: Type inference failed for: r1v9, types: [X.4nl] */
    @Override // p000X.AbstractC89044Df
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public OperationResult A0Q(C4G0 c4g0, C1NL c1nl) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ?? th = c1nl.A00;
        FetchMoreThreadsParams fetchMoreThreadsParams = (FetchMoreThreadsParams) th.getParcelable(C18M.A00(1298));
        boolean z = false;
        try {
        } catch (Throwable th2) {
            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
            throw th;
        }
        if (fetchMoreThreadsParams.A02 == 0) {
            z = true;
            th = this.A0F;
            EnumC57382hd enumC57382hd = fetchMoreThreadsParams.A07;
            C101094nn c101094nn = th.A0E;
            C101104no c101104noA00 = c101094nn.A00();
            try {
                if (enumC57382hd.ordinal() != 1) {
                    throw AnonymousClass002.A05(enumC57382hd, "Invalid virtual folder specified: ", AnonymousClass001.A0k());
                }
                C101104no c101104noA002 = c101094nn.A00();
                try {
                    C101134nr c101134nr = th.A09;
                    th = c101134nr.A03;
                    th.A01();
                    boolean zA1S = AnonymousClass001.A1S(c101134nr.A00);
                    if (c101104noA002 != null) {
                        c101104noA002.close();
                    }
                    if (zA1S) {
                        c101104noA002 = c101094nn.A00();
                        th.A01();
                        boolean z2 = c101134nr.A02;
                        if (c101104noA002 != null) {
                            c101104noA002.close();
                        }
                        boolean z3 = z2;
                        if (c101104noA00 != null) {
                            c101104noA00.close();
                        }
                        if (z3) {
                            C101074nl c101074nl = this.A0F;
                            C101094nn c101094nn2 = c101074nl.A0E;
                            C101104no c101104noA003 = c101094nn2.A00();
                            try {
                                C101104no c101104noA004 = c101094nn2.A00();
                                try {
                                    ThreadsCollection threadsCollection = ThreadsCollection.A03;
                                    C101134nr c101134nr2 = c101074nl.A09;
                                    C101094nn c101094nn3 = c101134nr2.A03;
                                    c101094nn3.A01();
                                    LinkedHashSet linkedHashSet = c101134nr2.A00;
                                    ImmutableList immutableListM410of = linkedHashSet == null ? ImmutableList.m410of() : ImmutableList.copyOf((Collection) linkedHashSet);
                                    ImmutableList.Builder builder = ImmutableList.builder();
                                    C4GG it = immutableListM410of.iterator();
                                    while (it.hasNext()) {
                                        ThreadSummary threadSummaryBJ9 = c101074nl.BJ9(ECF.A0m(it));
                                        if (threadSummaryBJ9 != null) {
                                            builder.add((Object) threadSummaryBJ9);
                                        }
                                    }
                                    th = builder.build();
                                    c101094nn3.A01();
                                    ThreadsCollection threadsCollection2 = new ThreadsCollection(th, c101134nr2.A01);
                                    if (c101104noA004 != null) {
                                        c101104noA004.close();
                                    }
                                    if (c101104noA003 != null) {
                                        c101104noA003.close();
                                    }
                                    FetchMoreThreadsResult fetchMoreThreadsResult = FetchMoreThreadsResult.A07;
                                    DataFetchDisposition dataFetchDisposition = DataFetchDisposition.A0D;
                                    EnumC28011By enumC28011By = fetchMoreThreadsParams.A04;
                                    HashSet hashSetA0x = AnonymousClass001.A0x();
                                    C4GG it2 = threadsCollection2.A01.iterator();
                                    while (it2.hasNext()) {
                                        ThreadSummary threadSummaryA0M = C18N.A0M(it2);
                                        C4GG it3 = threadSummaryA0M.A1B.iterator();
                                        while (it3.hasNext()) {
                                            ThreadParticipant threadParticipantA0j = AbstractC93734aB.A0j(it3);
                                            C2NN.A00(threadParticipantA0j);
                                            hashSetA0x.add(C2NN.A00(threadParticipantA0j));
                                        }
                                        C4GG it4 = threadSummaryA0M.A17.iterator();
                                        while (it4.hasNext()) {
                                            ThreadParticipant threadParticipantA0j2 = AbstractC93734aB.A0j(it4);
                                            C2NN.A00(threadParticipantA0j2);
                                            hashSetA0x.add(C2NN.A00(threadParticipantA0j2));
                                        }
                                    }
                                    HashSet hashSetA0x2 = AnonymousClass001.A0x();
                                    Iterator it5 = hashSetA0x.iterator();
                                    while (it5.hasNext()) {
                                        User userA00 = ((C48332Ba) C1C7.A04(this.A01, 65744)).A00((UserKey) it5.next());
                                        if (userA00 != null) {
                                            hashSetA0x2.add(userA00);
                                        }
                                    }
                                    return OperationResult.A05(new FetchMoreThreadsResult(dataFetchDisposition, enumC28011By, threadsCollection2, null, ImmutableList.copyOf((Collection) hashSetA0x2), null, System.currentTimeMillis()));
                                } finally {
                                    th = th;
                                }
                            } catch (Throwable th3) {
                                if (c101104noA003 == null) {
                                    throw th3;
                                }
                                c101104noA003.close();
                                throw th3;
                            }
                        }
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    if (c101104noA002 == null) {
                        throw th;
                    }
                    try {
                        c101104noA002.close();
                        throw th;
                    } catch (Throwable th5) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th5);
                        throw th;
                    }
                }
            } catch (Throwable th6) {
                if (c101104noA00 == null) {
                    throw th6;
                }
                c101104noA00.close();
                throw th6;
            }
        }
        OperationResult operationResultBQf = c4g0.BQf(c1nl);
        th = (FetchMoreThreadsResult) operationResultBQf.A09();
        C101144ns c101144nsA05 = AbstractC32168F3i.A05(this);
        EnumC57382hd enumC57382hd2 = fetchMoreThreadsParams.A07;
        C101074nl c101074nl2 = c101144nsA05.A03;
        ThreadsCollection threadsCollection3 = th.A03;
        C101104no c101104noA005 = c101074nl2.A0E.A00();
        try {
            if (z) {
                if (enumC57382hd2.ordinal() != 1) {
                    throw AnonymousClass002.A05(enumC57382hd2, "Invalid virtual folder specified: ", AnonymousClass001.A0k());
                }
                C101074nl.A0D(c101074nl2.A09, c101074nl2, threadsCollection3);
            } else {
                if (enumC57382hd2.ordinal() != 1) {
                    throw AnonymousClass002.A05(enumC57382hd2, "Invalid virtual folder specified: ", AnonymousClass001.A0k());
                }
                C101074nl.A0C(c101074nl2.A09, c101074nl2, threadsCollection3);
            }
            if (c101104noA005 == null) {
                return operationResultBQf;
            }
            c101104noA005.close();
            return operationResultBQf;
        } catch (Throwable th7) {
            if (c101104noA005 == null) {
                throw th7;
            }
            c101104noA005.close();
            throw th7;
        }
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0R(C4G0 c4g0, C1NL c1nl) {
        return A0Q(c4g0, c1nl);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0S(C4G0 c4g0, C1NL c1nl) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        H97 h97A04 = AbstractC32168F3i.A04(c1nl, this);
        try {
            OperationResult operationResultBQf = c4g0.BQf(c1nl);
            FetchMoreMessagesResult fetchMoreMessagesResult = (FetchMoreMessagesResult) operationResultBQf.A0A();
            if (fetchMoreMessagesResult != null) {
                if (((FetchMoreMessagesParams) C1NY.A00(c1nl, C18M.A00(417))).A04) {
                    C101144ns c101144nsA05 = AbstractC32168F3i.A05(this);
                    MessagesCollection messagesCollection = fetchMoreMessagesResult.A02;
                    C101074nl c101074nl = c101144nsA05.A03;
                    C101074nl.A0E(c101074nl.A0B, c101074nl, messagesCollection);
                } else if (fetchMoreMessagesResult.A02 != null) {
                    C101144ns c101144nsA052 = AbstractC32168F3i.A05(this);
                    MessagesCollection messagesCollection2 = fetchMoreMessagesResult.A02;
                    C0CO.A02(messagesCollection2);
                    C101074nl c101074nl2 = c101144nsA052.A03;
                    C101074nl.A0E(c101074nl2.A0A, c101074nl2, messagesCollection2);
                }
            }
            h97A04.close();
            return operationResultBQf;
        } catch (Throwable th) {
            try {
                h97A04.close();
                throw th;
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                throw th;
            }
        }
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0T(C4G0 c4g0, C1NL c1nl) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        H97 h97A04 = AbstractC32168F3i.A04(c1nl, this);
        try {
            OperationResult operationResultBQf = c4g0.BQf(c1nl);
            FetchMoreRecentMessagesResult fetchMoreRecentMessagesResult = (FetchMoreRecentMessagesResult) operationResultBQf.A0A();
            if (fetchMoreRecentMessagesResult != null && ((FetchMoreRecentMessagesParams) C1NY.A00(c1nl, C18M.A00(418))).A05) {
                C101144ns c101144nsA05 = AbstractC32168F3i.A05(this);
                MessagesCollection messagesCollection = fetchMoreRecentMessagesResult.A02;
                C101074nl c101074nl = c101144nsA05.A03;
                C101074nl.A0E(c101074nl.A0B, c101074nl, messagesCollection);
            }
            h97A04.close();
            return operationResultBQf;
        } catch (Throwable th) {
            try {
                h97A04.close();
                throw th;
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                throw th;
            }
        }
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0V(C4G0 c4g0, C1NL c1nl) {
        return A0U(c4g0, c1nl);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0W(C4G0 c4g0, C1NL c1nl) {
        return c4g0.BQf(c1nl);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0X(C4G0 c4g0, C1NL c1nl) {
        return A02(c4g0, c1nl);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0Y(C4G0 c4g0, C1NL c1nl) {
        C33719FuT c33719FuT = (C33719FuT) this.A0C.get();
        FbUserSession fbUserSession = this.A01;
        InterfaceC36387HQm interfaceC36387HQm = (InterfaceC36387HQm) C1C7.A04(fbUserSession, 98369);
        interfaceC36387HQm.Bei("handleFetchMoreVirtualThreads");
        try {
            FetchMoreVirtualFolderThreadsParams fetchMoreVirtualFolderThreadsParams = (FetchMoreVirtualFolderThreadsParams) c1nl.A00.getParcelable(C18M.A00(419));
            Preconditions.checkNotNull(fetchMoreVirtualFolderThreadsParams);
            OperationResult operationResultBQf = c4g0.BQf(c1nl);
            FetchVirtualFolderThreadsResult fetchVirtualFolderThreadsResult = (FetchVirtualFolderThreadsResult) operationResultBQf.A09();
            if (!fetchVirtualFolderThreadsResult.A00().A05.asBoolean(false)) {
                c33719FuT.A00.get();
                EnumC57382hd enumC57382hd = fetchMoreVirtualFolderThreadsParams.A02;
                ECH.A0f(fbUserSession).A03(fetchVirtualFolderThreadsResult.A02);
                C101074nl c101074nl = (C101074nl) C1C7.A04(fbUserSession, 98466);
                C101074nl.A0C(C101074nl.A04(c101074nl, enumC57382hd), c101074nl, fetchVirtualFolderThreadsResult.A01());
            }
            return operationResultBQf;
        } finally {
            interfaceC36387HQm.DGb();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x00a9 A[PHI: r1
      0x00a9: PHI (r1v3 ??) = (r1v2 ??), (r1v2 ??), (r1v2 ??), (r1v14 ??), (r1v17 ??) binds: [B:100:0x006a, B:101:0x006c, B:103:0x0072, B:113:0x0094, B:116:0x00a2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0135 A[Catch: all -> 0x0158, TRY_LEAVE, TryCatch #1 {all -> 0x0158, blocks: (B:137:0x0102, B:139:0x010a, B:141:0x0114, B:143:0x0118, B:145:0x011c, B:147:0x0126, B:149:0x012e, B:152:0x0135), top: B:178:0x0102, outer: #3 }] */
    /* JADX WARN: Type inference failed for: r1v10, types: [X.4np] */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v14, types: [X.4np] */
    /* JADX WARN: Type inference failed for: r1v17, types: [java.lang.Class, java.lang.Class<X.F3h>] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v8, types: [X.1iy] */
    /* JADX WARN: Type inference failed for: r2v4, types: [X.4ns] */
    @Override // p000X.AbstractC89044Df
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public OperationResult A0Z(C4G0 c4g0, C1NL c1nl) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        FetchThreadParams fetchThreadParams;
        OperationResult operationResultBQf;
        FetchThreadResult fetchThreadResult;
        DataFetchDisposition dataFetchDisposition;
        ThreadSummary threadSummary;
        ThreadSummary threadSummaryBJ9;
        FetchThreadParams fetchThreadParams2 = (FetchThreadParams) C1NY.A00(c1nl, "fetchThreadParams");
        ThreadKey threadKeyA00 = fetchThreadParams2.A05.A00();
        ((C1XE) this.A03.get()).A04(C28Q.A05, AnonymousClass001.A0Z(threadKeyA00, "fetchThread (CSH). ", AnonymousClass001.A0k()));
        ImmutableList immutableList = fetchThreadParams2.A06;
        C48332Ba c48332Ba = (C48332Ba) C1C7.A04(this.A01, 65744);
        if (immutableList != null && !fetchThreadParams2.A09) {
            c48332Ba.A04(immutableList, true);
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("fetch_location", AbstractC33021Fhz.A00(C0RG.A00));
        long jCurrentTimeMillis = System.currentTimeMillis();
        GQd gQd = this.A0G;
        FetchThreadResult fetchThreadResultA05 = gQd.A05(c1nl);
        ?? r1 = "thread_cache_duration";
        mapA0w.put("thread_cache_duration", Long.toString(System.currentTimeMillis() - jCurrentTimeMillis));
        Object objA05 = AbstractC272018e.A05(66265);
        if (fetchThreadResultA05 == null && threadKeyA00 != null && ThreadKey.A0q(threadKeyA00)) {
            C101074nl c101074nl = gQd.A02;
            C101104no c101104noA05 = C101074nl.A05(c101074nl);
            try {
                try {
                    r1 = c101074nl.A0C;
                    r1.A04.A01();
                    boolean zContains = r1.A00.contains(threadKeyA00);
                    if (c101104noA05 != null) {
                        c101104noA05.close();
                    }
                    if (zContains) {
                        User userA00 = c48332Ba.A00(AbstractC93744aC.A0P(threadKeyA00.A02));
                        if (userA00 == null) {
                            r1 = C32167F3h.class;
                            C18960nH.A03(r1, "Null other user when fetching a thread marked as non-existent. This shouldn't happen!");
                            if (FetchThreadResult.A00(fetchThreadParams2, fetchThreadResultA05)) {
                                CallerContext callerContext = c1nl.A02;
                                fetchThreadParams = (FetchThreadParams) C1NY.A00(c1nl, "fetchThreadParams");
                                H97 h97A00 = A00(callerContext, this);
                                operationResultBQf = c4g0.BQf(c1nl);
                                if (operationResultBQf.success) {
                                    threadSummary = fetchThreadResult.A05;
                                    if (threadSummary != null) {
                                        ?? A05 = AbstractC32168F3i.A05(this);
                                        r1 = fetchThreadParams.A09;
                                        A05.A0A(fetchThreadResult, fetchThreadParams.A01, r1);
                                    }
                                }
                                if (operationResultBQf.success) {
                                }
                            }
                        } else {
                            FetchThreadResult fetchThreadResult2 = FetchThreadResult.A0C;
                            C113095Sc c113095Sc = new C113095Sc();
                            c113095Sc.A01 = DataFetchDisposition.A0D;
                            c113095Sc.A06 = ImmutableList.m412of((Object) userA00, objA05);
                            c113095Sc.A00 = -1L;
                            operationResultBQf = OperationResult.A05(c113095Sc.A00());
                            Bundle bundle = operationResultBQf.resultDataBundle;
                            if (bundle != null) {
                                bundle.putString(Property.SYMBOL_Z_ORDER_SOURCE, "cache");
                                return operationResultBQf;
                            }
                        }
                    }
                } catch (Throwable th) {
                    if (c101104noA05 == null) {
                        throw th;
                    }
                    c101104noA05.close();
                    throw th;
                }
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(r1, th2);
                throw r1;
            }
        } else {
            if (!FetchThreadResult.A00(fetchThreadParams2, fetchThreadResultA05) || fetchThreadResultA05 == null) {
                CallerContext callerContext2 = c1nl.A02;
                fetchThreadParams = (FetchThreadParams) C1NY.A00(c1nl, "fetchThreadParams");
                H97 h97A002 = A00(callerContext2, this);
                try {
                    operationResultBQf = c4g0.BQf(c1nl);
                    if (operationResultBQf.success && (dataFetchDisposition = (fetchThreadResult = (FetchThreadResult) operationResultBQf.A09()).A02) != null && dataFetchDisposition.A08) {
                        threadSummary = fetchThreadResult.A05;
                        if (threadSummary != null || (threadSummaryBJ9 = this.A0F.BJ9(threadSummary.A0i)) == null) {
                            ?? A052 = AbstractC32168F3i.A05(this);
                            r1 = fetchThreadParams.A09;
                            A052.A0A(fetchThreadResult, fetchThreadParams.A01, r1);
                        } else {
                            long j = threadSummary.A0L;
                            if (j == -1 || j >= threadSummaryBJ9.A0L) {
                            }
                        }
                    }
                } finally {
                    h97A002.close();
                }
            } else {
                mapA0w.put("fetch_location", AbstractC33021Fhz.A00(C0RG.A01));
                operationResultBQf = OperationResult.A05(fetchThreadResultA05);
                Bundle bundle2 = operationResultBQf.resultDataBundle;
                if (bundle2 != null) {
                    bundle2.putString(Property.SYMBOL_Z_ORDER_SOURCE, "cache");
                }
            }
            if (operationResultBQf.success) {
                FetchThreadResult fetchThreadResult3 = (FetchThreadResult) operationResultBQf.A09();
                if (threadKeyA00 != null && ThreadKey.A0q(threadKeyA00) && (r1 = fetchThreadResult3.A02.A07) == EnumC37111iy.SERVER && fetchThreadResult3.A03 == null && fetchThreadResult3.A05 == null) {
                    C101074nl c101074nl2 = AbstractC32168F3i.A05(this).A03;
                    C101104no c101104noA052 = C101074nl.A05(c101074nl2);
                    try {
                        r1 = c101074nl2.A0C;
                        r1.A04.A01();
                        r1.A00.add(threadKeyA00);
                        if (c101104noA052 != null) {
                            c101104noA052.close();
                        }
                    } catch (Throwable th3) {
                        if (c101104noA052 == null) {
                            throw th3;
                        }
                        c101104noA052.close();
                        throw th3;
                    }
                }
                Map map = fetchThreadResult3.A00;
                if (map != null) {
                    mapA0w.putAll(map);
                }
                ((C83263ta) this.A05.get()).A01(mapA0w);
            }
        }
        return operationResultBQf;
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0a(C4G0 c4g0, C1NL c1nl) {
        GQd gQd = this.A0G;
        EnumC28011By enumC28011By = EnumC28011By.A0M;
        if (gQd.A02.Bbt(enumC28011By)) {
            FetchThreadKeyByParticipantsParams fetchThreadKeyByParticipantsParams = (FetchThreadKeyByParticipantsParams) c1nl.A00.getParcelable(C18M.A00(425));
            ArrayList arrayListA0v = AnonymousClass001.A0v(GQd.A00(gQd, enumC28011By, null).A07.A01);
            Collections.sort(arrayListA0v, FetchThreadKeyByParticipantsParams.A07);
            ImmutableList immutableListCopyOf = ImmutableList.copyOf(AbstractC53412Zr.A00(fetchThreadKeyByParticipantsParams.A02, arrayListA0v));
            if (!immutableListCopyOf.isEmpty()) {
                FetchThreadByParticipantsResult fetchThreadByParticipantsResult = new FetchThreadByParticipantsResult();
                fetchThreadByParticipantsResult.A00 = immutableListCopyOf;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return OperationResult.A05(fetchThreadByParticipantsResult);
            }
        }
        return c4g0.BQf(c1nl);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0108 A[PHI: r1
      0x0108: PHI (r1v21 X.56B) = (r1v36 X.56B), (r1v37 X.56B) binds: [B:168:0x00fc, B:170:0x0106] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0184 A[Catch: all -> 0x01a1, TryCatch #0 {all -> 0x01a1, blocks: (B:203:0x016f, B:205:0x0184, B:207:0x018e), top: B:223:0x016f, outer: #3 }] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [com.facebook.messaging.model.threads.ThreadsCollection] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v18, types: [X.1OF] */
    /* JADX WARN: Type inference failed for: r1v19, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    @Override // p000X.AbstractC89044Df
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public OperationResult A0b(C4G0 c4g0, C1NL c1nl) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        EnumC28211Dd enumC28211Dd;
        boolean zBbs;
        OperationResult operationResultA05;
        Bundle bundle;
        H97 h97A04;
        FetchThreadListResult fetchThreadListResult;
        boolean zA0f;
        C56542fw c56542fw;
        Bundle bundle2 = c1nl.A00;
        String strA00 = C18M.A00(1300);
        FetchThreadListParams fetchThreadListParams = (FetchThreadListParams) bundle2.getParcelable(strA00);
        Preconditions.checkNotNull(fetchThreadListParams);
        EnumC28011By enumC28011By = fetchThreadListParams.A04;
        ThreadKey threadKey = fetchThreadListParams.A06;
        Preconditions.checkArgument(AnonymousClass001.A1T(enumC28011By) != AnonymousClass001.A1T(threadKey));
        ((C1XE) this.A03.get()).A05(C28Q.A05, "fetchThreadList (CSH) (folderName=%s, parentThreadKey=%s)", ECH.A10("none", enumC28011By), ECH.A10("none", threadKey));
        MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) C272118f.A01(66918);
        String string = this.A0E.toString();
        messagingPerformanceLogger.A0h(AbstractC10760Rg.A0Z("fetch_thread_list_operation_begin_", string));
        Object objA01 = C272118f.A01(66919);
        synchronized (objA01) {
        }
        GQd gQd = this.A0G;
        FetchThreadListParams fetchThreadListParamsA03 = fetchThreadListParams;
        if (threadKey != null) {
            C56532fv c56532fv = (C56532fv) C1C7.A04(gQd.A01, 16823);
            EnumC28211Dd enumC28211Dd2 = fetchThreadListParams.A02;
            synchronized (c56532fv) {
                try {
                    threadKey.toString();
                    if (enumC28211Dd2 == EnumC28211Dd.A03 || enumC28211Dd2 == EnumC28211Dd.A05 || enumC28211Dd2 == EnumC28211Dd.A02) {
                        c56542fw = new C56542fw(enumC28211Dd2);
                    } else {
                        c56532fv.A01.A00.get();
                        c56542fw = new C56542fw(enumC28211Dd2);
                    }
                } finally {
                }
            }
            EnumC28211Dd enumC28211Dd3 = c56542fw.A00;
            if (enumC28211Dd3 == null) {
                enumC28211Dd3 = EnumC28211Dd.A04;
            }
            if (enumC28211Dd3 != enumC28211Dd2) {
                fetchThreadListParamsA03 = A03(enumC28211Dd3, enumC28011By, threadKey, fetchThreadListParams);
            }
        } else {
            Preconditions.checkArgument(enumC28011By != null);
            C56532fv c56532fv2 = (C56532fv) C1C7.A04(gQd.A01, 16823);
            if (enumC28011By == null || (enumC28211Dd = c56532fv2.A00(fetchThreadListParams.A02, enumC28011By).A00) == null) {
                enumC28211Dd = EnumC28211Dd.A04;
            }
            if (enumC28211Dd != fetchThreadListParams.A02) {
                fetchThreadListParamsA03 = A03(enumC28211Dd, enumC28011By, threadKey, fetchThreadListParams);
            }
        }
        if (fetchThreadListParams != fetchThreadListParamsA03) {
            bundle2.putParcelable(strA00, fetchThreadListParamsA03);
            fetchThreadListParams = fetchThreadListParamsA03;
        }
        EnumC28211Dd enumC28211Dd4 = fetchThreadListParams.A02;
        int i = fetchThreadListParams.A01;
        ?? th = 3;
        th = 3;
        th = 3;
        th = 3;
        th = 3;
        th = 3;
        th = 3;
        if (threadKey != null) {
            int iOrdinal = enumC28211Dd4.ordinal();
            if (iOrdinal != 3) {
                if (iOrdinal == 0 || iOrdinal == 2) {
                    zA0f = gQd.A02.A0f(threadKey);
                }
                h97A04 = AbstractC32168F3i.A04(c1nl, this);
                try {
                    operationResultA05 = c4g0.BQf(c1nl);
                    fetchThreadListResult = (FetchThreadListResult) operationResultA05.A0A();
                    Preconditions.checkNotNull(fetchThreadListResult);
                    if (fetchThreadListResult.A02.A08 && (!r1.A05.asBoolean(false))) {
                        AbstractC32168F3i.A05(this).A08(fetchThreadListResult);
                        th = ECF.A0e(this.A07);
                        th.A0L("CacheServiceHandler.handleFetchThreadList");
                    }
                    h97A04.close();
                } catch (Throwable th2) {
                    h97A04.close();
                    throw th2;
                }
            } else {
                C101074nl c101074nl = gQd.A02;
                C101104no c101104noA05 = C101074nl.A05(c101074nl);
                try {
                    try {
                        C56B c56bA03 = C101074nl.A03(c101074nl, threadKey);
                        C56B c56b = c56bA03;
                        if (c56bA03 != null) {
                            c56bA03.A06.A01();
                            th = c56bA03.A03;
                            zA0f = true;
                            th = th;
                            c56b = th;
                            if (th == 0) {
                                zA0f = false;
                                th = c56b;
                            }
                        }
                    } catch (Throwable th3) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th3);
                        throw th;
                    }
                } finally {
                    th = th;
                    if (c101104noA05 != null) {
                        c101104noA05.close();
                    }
                    throw th;
                }
            }
            if (zA0f && i == 0) {
                operationResultA05 = OperationResult.A05(threadKey == null ? GQd.A00(gQd, null, threadKey) : GQd.A00(gQd, enumC28011By, null));
                bundle = operationResultA05.resultDataBundle;
                if (bundle != null) {
                    bundle.putString(Property.SYMBOL_Z_ORDER_SOURCE, "cache");
                }
            } else {
                h97A04 = AbstractC32168F3i.A04(c1nl, this);
                operationResultA05 = c4g0.BQf(c1nl);
                fetchThreadListResult = (FetchThreadListResult) operationResultA05.A0A();
                Preconditions.checkNotNull(fetchThreadListResult);
                if (fetchThreadListResult.A02.A08) {
                    AbstractC32168F3i.A05(this).A08(fetchThreadListResult);
                    th = ECF.A0e(this.A07);
                    th.A0L("CacheServiceHandler.handleFetchThreadList");
                }
                h97A04.close();
            }
        } else {
            Preconditions.checkArgument(enumC28011By != null);
            int iOrdinal2 = enumC28211Dd4.ordinal();
            if (iOrdinal2 != 3) {
                if ((iOrdinal2 == 0 || iOrdinal2 == 2) && enumC28011By != null) {
                    zBbs = gQd.A02.Bbt(enumC28011By);
                    if (zBbs) {
                        if (i != 0) {
                            th = gQd.A02.BIz(enumC28011By);
                            if (th.A02 || th.A01.size() >= i) {
                            }
                        }
                        operationResultA05 = OperationResult.A05(threadKey == null ? GQd.A00(gQd, null, threadKey) : GQd.A00(gQd, enumC28011By, null));
                        bundle = operationResultA05.resultDataBundle;
                        if (bundle != null) {
                        }
                    }
                }
                h97A04 = AbstractC32168F3i.A04(c1nl, this);
                operationResultA05 = c4g0.BQf(c1nl);
                fetchThreadListResult = (FetchThreadListResult) operationResultA05.A0A();
                Preconditions.checkNotNull(fetchThreadListResult);
                if (fetchThreadListResult.A02.A08) {
                }
                h97A04.close();
            } else {
                if (enumC28011By != null) {
                    zBbs = gQd.A02.Bbs(enumC28011By);
                    if (zBbs) {
                    }
                }
                h97A04 = AbstractC32168F3i.A04(c1nl, this);
                operationResultA05 = c4g0.BQf(c1nl);
                fetchThreadListResult = (FetchThreadListResult) operationResultA05.A0A();
                Preconditions.checkNotNull(fetchThreadListResult);
                if (fetchThreadListResult.A02.A08) {
                }
                h97A04.close();
            }
        }
        messagingPerformanceLogger.A0h(AbstractC10760Rg.A0Z("fetch_thread_list_operation_end_", string));
        synchronized (objA01) {
        }
        return operationResultA05;
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0c(C4G0 c4g0, C1NL c1nl) {
        return c4g0.BQf(c1nl);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0d(C4G0 c4g0, C1NL c1nl) {
        return A0Z(c4g0, c1nl);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0e(C4G0 c4g0, C1NL c1nl) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ThreadSummary threadSummaryBJ9;
        FetchThreadParams fetchThreadParams = (FetchThreadParams) C1NY.A00(c1nl, "fetchThreadParams");
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        HashSet hashSetA0x = AnonymousClass001.A0x();
        HashMap mapA0w = AnonymousClass001.A0w();
        Bundle bundle = c1nl.A00;
        FetchThreadParams fetchThreadParams2 = (FetchThreadParams) bundle.getParcelable("fetchThreadParams");
        ImmutableSet immutableSet = fetchThreadParams2.A05.A00;
        C0SJ c0sj = new C0SJ(0);
        ImmutableList immutableList = fetchThreadParams2.A06;
        if (immutableList != null) {
            ((C48332Ba) C1C7.A04(this.A01, 65744)).A04(immutableList, true);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        GQd gQd = this.A0G;
        EnumC28211Dd enumC28211Dd = fetchThreadParams2.A03;
        int i = fetchThreadParams2.A01;
        C0SJ c0sj2 = new C0SJ(0);
        C4GG it = immutableSet.iterator();
        while (it.hasNext()) {
            ThreadKey threadKeyA0m = ECF.A0m(it);
            ThreadSummary threadSummaryBJ92 = gQd.A02.BJ9(threadKeyA0m);
            if (GQd.A02(enumC28211Dd, gQd, threadSummaryBJ92, i)) {
                c0sj2.put(threadKeyA0m, GQd.A01(gQd, threadSummaryBJ92));
            }
        }
        long jCurrentTimeMillis2 = (System.currentTimeMillis() - jCurrentTimeMillis) / Math.max(immutableSet.size(), 1);
        C4GG it2 = immutableSet.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            Object obj = c0sj2.get(next);
            HashMap mapA0w2 = AnonymousClass001.A0w();
            mapA0w2.put("thread_cache_duration", Long.toString(jCurrentTimeMillis2));
            mapA0w2.put("fetch_location", AbstractC33021Fhz.A00(obj != null ? C0RG.A01 : C0RG.A00));
            mapA0w.put(next, mapA0w2);
            c0sj.put(next, obj);
        }
        int size = c0sj.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object objA04 = c0sj.A04(i2);
            FetchThreadResult fetchThreadResult = (FetchThreadResult) c0sj.A06(i2);
            if (fetchThreadResult == null || FetchThreadResult.A00(fetchThreadParams, fetchThreadResult)) {
                hashSetA0x.add(objA04);
            } else {
                arrayListA0t.add(fetchThreadResult);
            }
        }
        if (!hashSetA0x.isEmpty()) {
            String str = c1nl.A05;
            String str2 = c1nl.A06;
            C30261Mx c30261Mx = c1nl.A04;
            CallerContext callerContext = c1nl.A02;
            FbUserSession fbUserSession = c1nl.A01;
            C30281Mz c30281Mz = c1nl.A03;
            ThreadCriteria threadCriteria = fetchThreadParams.A05;
            bundle.putParcelable("fetchThreadParams", new FetchThreadParams(fetchThreadParams.A03, fetchThreadParams.A04, new ThreadCriteria(threadCriteria.A01, hashSetA0x), fetchThreadParams.A06, fetchThreadParams.A01, fetchThreadParams.A02, fetchThreadParams.A07, fetchThreadParams.A08, fetchThreadParams.A00, fetchThreadParams.A09, fetchThreadParams.A0A));
            C1NL c1nl2 = new C1NL(bundle, fbUserSession, callerContext, c30281Mz, c30261Mx, str, str2);
            H97 h97A04 = AbstractC32168F3i.A04(c1nl2, this);
            try {
                ArrayList arrayListA0E = c4g0.BQf(c1nl2).A0E();
                if (arrayListA0E != null) {
                    Iterator it3 = arrayListA0E.iterator();
                    while (it3.hasNext()) {
                        FetchThreadResult fetchThreadResult2 = (FetchThreadResult) it3.next();
                        Map map = fetchThreadResult2.A00;
                        ThreadSummary threadSummary = fetchThreadResult2.A05;
                        if (map != null && threadSummary != null) {
                            ThreadKey threadKey = threadSummary.A0i;
                            Map mapA0w3 = (Map) mapA0w.get(threadKey);
                            if (mapA0w3 == null) {
                                mapA0w3 = AnonymousClass001.A0w();
                                mapA0w.put(threadKey, mapA0w3);
                            }
                            mapA0w3.putAll(map);
                        }
                    }
                    Iterator it4 = arrayListA0E.iterator();
                    while (it4.hasNext()) {
                        FetchThreadResult fetchThreadResult3 = (FetchThreadResult) it4.next();
                        if (fetchThreadResult3.A02.A08) {
                            ThreadSummary threadSummary2 = fetchThreadResult3.A05;
                            if (threadSummary2 != null && (threadSummaryBJ9 = this.A0F.BJ9(threadSummary2.A0i)) != null) {
                                long j = threadSummary2.A0L;
                                if (j == -1 || j >= threadSummaryBJ9.A0L) {
                                }
                            }
                            FetchThreadParams fetchThreadParams3 = (FetchThreadParams) c1nl2.A00.getParcelable("fetchThreadParams");
                            AbstractC32168F3i.A05(this).A0A(fetchThreadResult3, fetchThreadParams3.A01, fetchThreadParams3.A09);
                        }
                    }
                }
                h97A04.close();
                if (arrayListA0E != null) {
                    arrayListA0t.addAll(arrayListA0E);
                }
            } catch (Throwable th) {
                try {
                    h97A04.close();
                    throw th;
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    throw th;
                }
            }
        }
        C83263ta c83263ta = (C83263ta) this.A05.get();
        Collection collectionValues = mapA0w.values();
        C24750yX.A0G(collectionValues, 0);
        Iterator it5 = collectionValues.iterator();
        C24750yX.A0C(it5);
        while (it5.hasNext()) {
            c83263ta.A01((Map) it5.next());
        }
        return OperationResult.A07(arrayListA0t);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0f(C4G0 c4g0, C1NL c1nl) {
        return c4g0.BQf(c1nl);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0095  */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.AbstractMap, java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.util.AbstractMap, java.util.HashMap] */
    @Override // p000X.AbstractC89044Df
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public OperationResult A0g(C4G0 c4g0, C1NL c1nl) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ?? A0w;
        FetchUnreadMessageParams fetchUnreadMessageParams = (FetchUnreadMessageParams) c1nl.A00.getParcelable("fetchUnreadMessageParams");
        if (fetchUnreadMessageParams != null) {
            ThreadKey threadKey = fetchUnreadMessageParams.A01;
            if (threadKey != null) {
                C101074nl c101074nl = this.A0F;
                ThreadSummary threadSummaryBJ9 = c101074nl.BJ9(threadKey);
                if (threadSummaryBJ9 != null && c101074nl.Bbv(threadKey, 0)) {
                    if (threadSummaryBJ9.A0O != 0) {
                        MessagesCollection messagesCollectionA0V = c101074nl.A0V(threadKey);
                        if (messagesCollectionA0V != null) {
                            A0w = AnonymousClass001.A0w();
                            A0w.put(threadSummaryBJ9, messagesCollectionA0V);
                        }
                    }
                }
                return c4g0.BQf(c1nl);
            }
            C101074nl c101074nl2 = this.A0F;
            EnumC28011By enumC28011By = EnumC28011By.A0M;
            if (c101074nl2.Bbt(enumC28011By)) {
                C101104no c101104noA05 = C101074nl.A05(c101074nl2);
                try {
                    C56B c56bA01 = C101074nl.A01(c101074nl2, enumC28011By);
                    A0w = AnonymousClass001.A0w();
                    if (c56bA01 != null) {
                        c56bA01.A06.A01();
                        Iterator it = c56bA01.A05.A01.iterator();
                        while (it.hasNext()) {
                            ThreadSummary threadSummaryA0M = C18N.A0M(it);
                            ThreadKey threadKey2 = threadSummaryA0M.A0i;
                            if (c101074nl2.Bbv(threadKey2, 0)) {
                                if (threadSummaryA0M.A0O > 0) {
                                    MessagesCollection messagesCollectionA0V2 = c101074nl2.A0V(threadKey2);
                                    if (messagesCollectionA0V2 != null) {
                                        A0w.put(threadSummaryA0M, messagesCollectionA0V2);
                                    }
                                }
                            }
                            if (c101104noA05 != null) {
                                c101104noA05.close();
                            }
                        }
                    }
                    if (c101104noA05 != null) {
                        c101104noA05.close();
                    }
                } catch (Throwable th) {
                    if (c101104noA05 != null) {
                        try {
                            c101104noA05.close();
                            throw th;
                        } catch (Throwable th2) {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                            throw th;
                        }
                    }
                    throw th;
                }
            }
            return c4g0.BQf(c1nl);
        }
        A0w = Collections.EMPTY_MAP;
        ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf((Map) A0w);
        FetchUnreadMessageResult fetchUnreadMessageResult = new FetchUnreadMessageResult();
        fetchUnreadMessageResult.A00 = immutableMapCopyOf;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return OperationResult.A05(fetchUnreadMessageResult);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0h(C4G0 c4g0, C1NL c1nl) {
        return A01(c4g0, c1nl);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0i(C4G0 c4g0, C1NL c1nl) {
        C33719FuT c33719FuT = (C33719FuT) this.A0C.get();
        FbUserSession fbUserSession = this.A01;
        InterfaceC36387HQm interfaceC36387HQm = (InterfaceC36387HQm) C1C7.A04(fbUserSession, 98369);
        interfaceC36387HQm.Bei("handleFetchVirtualThreads");
        try {
            FetchVirtualFolderThreadsParams fetchVirtualFolderThreadsParams = (FetchVirtualFolderThreadsParams) c1nl.A00.getParcelable(C18M.A00(420));
            Preconditions.checkNotNull(fetchVirtualFolderThreadsParams);
            OperationResult operationResultBQf = c4g0.BQf(c1nl);
            FetchVirtualFolderThreadsResult fetchVirtualFolderThreadsResult = (FetchVirtualFolderThreadsResult) operationResultBQf.A09();
            if (!fetchVirtualFolderThreadsResult.A00().A05.asBoolean(false)) {
                C33720FuU c33720FuU = (C33720FuU) c33719FuT.A00.get();
                EnumC57382hd enumC57382hd = fetchVirtualFolderThreadsParams.A01;
                C101074nl c101074nl = (C101074nl) C1C7.A04(fbUserSession, 98466);
                ThreadsCollection threadsCollectionA01 = fetchVirtualFolderThreadsResult.A01();
                C101074nl.A0D(C101074nl.A04(c101074nl, enumC57382hd), c101074nl, threadsCollectionA01);
                ECH.A0f(fbUserSession).A03(fetchVirtualFolderThreadsResult.A02);
                ((C1OA) c33720FuU.A00.get()).A01(fbUserSession, EnumC28011By.A0M, threadsCollectionA01);
            }
            return operationResultBQf;
        } finally {
            interfaceC36387HQm.DGb();
        }
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0l(C4G0 c4g0, C1NL c1nl) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        H97 h97A04 = AbstractC32168F3i.A04(c1nl, this);
        try {
            OperationResult operationResultBQf = c4g0.BQf(c1nl);
            if (operationResultBQf != null && operationResultBQf.success) {
                MarkFolderSeenResult markFolderSeenResult = (MarkFolderSeenResult) operationResultBQf.A0A();
                if (markFolderSeenResult == null) {
                    h97A04.close();
                    return null;
                }
                C101144ns c101144nsA05 = AbstractC32168F3i.A05(this);
                EnumC28011By enumC28011By = markFolderSeenResult.A01;
                long j = markFolderSeenResult.A00;
                C101074nl c101074nl = c101144nsA05.A03;
                c101074nl.A0X(new FolderCounts(c101074nl.ApG(enumC28011By).A00, 0, j), enumC28011By);
                c101144nsA05.A02.A0E(enumC28011By);
            }
            h97A04.close();
            return operationResultBQf;
        } catch (Throwable th) {
            try {
                h97A04.close();
                throw th;
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC89044Df
    public OperationResult A0m(C4G0 c4g0, C1NL c1nl) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ThreadSummary threadSummaryBJ9;
        Bundle bundle = c1nl.A00;
        String strA00 = C18M.A00(474);
        MarkThreadsParams markThreadsParams = (MarkThreadsParams) bundle.getParcelable(strA00);
        Integer num = markThreadsParams.A02;
        Integer num2 = C0RG.A00;
        if (num == num2) {
            ImmutableList.Builder builder = ImmutableList.builder();
            boolean z = markThreadsParams.A03;
            C4GG it = markThreadsParams.A00.iterator();
            while (it.hasNext()) {
                MarkThreadFields markThreadFields = (MarkThreadFields) it.next();
                ThreadKey threadKey = markThreadFields.A06;
                boolean z2 = markThreadFields.A07;
                long j = markThreadFields.A02;
                long j2 = markThreadFields.A04;
                EnumC28011By enumC28011By = markThreadFields.A05;
                long j3 = markThreadFields.A01;
                if (z2 && (threadSummaryBJ9 = this.A0G.A02.BJ9(threadKey)) != null) {
                    long j4 = threadSummaryBJ9.A0C;
                    if (j4 > j2) {
                        j2 = j4;
                    }
                }
                builder.add((Object) new MarkThreadFields(enumC28011By, threadKey, j3, j, -1L, j2, z2));
            }
            markThreadsParams = new MarkThreadsParams(builder, num, z);
        }
        HashMultimap hashMultimap = new HashMultimap();
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        ImmutableMap.Builder builderA15 = ECF.A15();
        ImmutableList immutableList = markThreadsParams.A00;
        C4GG it2 = immutableList.iterator();
        while (it2.hasNext()) {
            MarkThreadFields markThreadFields2 = (MarkThreadFields) it2.next();
            EnumC28011By enumC28011By2 = markThreadFields2.A05;
            if (enumC28011By2 == null) {
                enumC28011By2 = EnumC28011By.A0M;
            }
            hashMultimap.Cjv(enumC28011By2, markThreadFields2);
            if (enumC28011By2 == EnumC28011By.A09 && !markThreadFields2.A07) {
                builderA0x.add((Object) markThreadFields2.A06);
            } else if (markThreadFields2.A07) {
                ThreadKey threadKey2 = markThreadFields2.A06;
                builderA0x.add((Object) threadKey2);
                if (enumC28011By2 == EnumC28011By.A0Q) {
                    builderA15.put(threadKey2, Long.valueOf(markThreadFields2.A04));
                }
            }
        }
        Integer num3 = markThreadsParams.A02;
        H97 h97A04 = AbstractC32168F3i.A04(c1nl, this);
        try {
            for (EnumC28011By enumC28011By3 : hashMultimap.keySet()) {
                C101144ns c101144nsA05 = AbstractC32168F3i.A05(this);
                ImmutableList.Builder builder2 = ImmutableList.builder();
                builder2.addAll(ImmutableList.copyOf((Collection) hashMultimap.AWR(enumC28011By3)));
                MarkThreadsParams markThreadsParams2 = new MarkThreadsParams(builder2, num3, true);
                Integer num4 = markThreadsParams2.A02;
                if (num4 == num2) {
                    C4GG it3 = markThreadsParams2.A00.iterator();
                    while (it3.hasNext()) {
                        c101144nsA05.A03.A0e((MarkThreadFields) it3.next(), -1L);
                    }
                } else if (num4 == C0RG.A01) {
                    C4GG it4 = markThreadsParams2.A00.iterator();
                    while (it4.hasNext()) {
                        MarkThreadFields markThreadFields3 = (MarkThreadFields) it4.next();
                        C101074nl c101074nl = c101144nsA05.A03;
                        ThreadKey threadKey3 = markThreadFields3.A06;
                        EnumC28011By enumC28011By4 = markThreadFields3.A07 ? EnumC28011By.A09 : EnumC28011By.A0M;
                        EnumC28011By enumC28011By5 = markThreadFields3.A05;
                        if (enumC28011By4 != enumC28011By5) {
                            C101104no c101104noA05 = C101074nl.A05(c101074nl);
                            try {
                                C101074nl.A0N(c101074nl, threadKey3);
                                ThreadSummary threadSummaryA01 = c101074nl.A0C.A01(threadKey3);
                                if (threadSummaryA01 != null) {
                                    C101074nl.A0J(c101074nl, enumC28011By5, null, threadKey3);
                                    C2MQ c2mqA0n = ECF.A0n(threadSummaryA01);
                                    c2mqA0n.A0c = enumC28011By4;
                                    C101074nl.A0K(c101074nl, enumC28011By4, null, ECF.A0q(c2mqA0n));
                                }
                                if (c101104noA05 != null) {
                                    c101104noA05.close();
                                }
                            } finally {
                            }
                        }
                    }
                } else if (num4 == C0RG.A0C) {
                    ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
                    C4GG it5 = markThreadsParams2.A00.iterator();
                    while (it5.hasNext()) {
                        builderA0x2.add((Object) ((MarkThreadFields) it5.next()).A06);
                    }
                    c101144nsA05.A03.A0Y(enumC28011By3, builderA0x2.build());
                }
            }
            ImmutableList immutableListBuild = builderA0x.build();
            if (!immutableListBuild.isEmpty()) {
                if (num3 == num2) {
                    if (((MarkThreadFields) immutableList.get(0)).A07) {
                        C1OF.A04(this.A01, ECF.A0e(this.A07), AnonymousClass000.A00(119), "CacheServiceHandler.handleMarkThreads", AnonymousClass001.A0v(immutableListBuild));
                    } else {
                        ECF.A0e(this.A07).A0C(this.A01, immutableListBuild, "CacheServiceHandler.handleMarkThreads");
                    }
                } else if (num3 == C0RG.A01 || num3 == C0RG.A0C) {
                    ECF.A0e(this.A07).A0B(this.A01, immutableListBuild, "CacheServiceHandler.handleMarkThreads");
                }
            }
            if (!hashMultimap.isEmpty()) {
                C0M4 c0m4 = this.A07;
                ECF.A0e(c0m4).A0N(false);
                if (((AbstractMapBasedMultimap) hashMultimap).A01.containsKey(EnumC28011By.A0Q)) {
                    ECF.A0e(c0m4).A06();
                }
            }
            ImmutableMap immutableMapBuild = builderA15.build();
            if (!immutableMapBuild.isEmpty()) {
                C101144ns c101144nsA052 = AbstractC32168F3i.A05(this);
                HashSet hashSet = new HashSet(immutableMapBuild.size());
                C4GG c4ggA0S = AbstractC93744aC.A0S(immutableMapBuild);
                while (c4ggA0S.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(c4ggA0S);
                    ThreadKey threadKey4 = (ThreadKey) entryA13.getKey();
                    entryA13.getValue();
                    C82663sU c82663sUA0U = c101144nsA052.A03.A0U(threadKey4);
                    Object obj = c82663sUA0U.A00;
                    if (obj != null) {
                        hashSet.add(obj);
                    }
                    Object obj2 = c82663sUA0U.A01;
                    if (obj2 != null) {
                        hashSet.add(obj2);
                    }
                }
                if (!hashSet.isEmpty()) {
                    ECF.A0e(this.A07).A0A(this.A01, ImmutableList.copyOf((Collection) hashSet), "CacheServiceHandler.maybeHandleMarkThreadsForMontage");
                }
            }
            bundle.putParcelable(strA00, markThreadsParams);
            OperationResult operationResultBQf = c4g0.BQf(c1nl);
            h97A04.close();
            return operationResultBQf;
        } catch (Throwable th) {
            try {
                h97A04.close();
                throw th;
            } finally {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th);
            }
        }
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0n(C4G0 c4g0, C1NL c1nl) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ThreadSummary threadSummary;
        H97 h97A04 = AbstractC32168F3i.A04(c1nl, this);
        try {
            OperationResult operationResultBQf = c4g0.BQf(c1nl);
            FetchThreadResult fetchThreadResult = (FetchThreadResult) operationResultBQf.A0A();
            if (fetchThreadResult != null && (threadSummary = fetchThreadResult.A05) != null) {
                C101144ns c101144nsA05 = AbstractC32168F3i.A05(this);
                c101144nsA05.A03.A0c(threadSummary);
                FbUserSession fbUserSession = c101144nsA05.A00;
                ((C48332Ba) C1C7.A04(fbUserSession, 65744)).A03(fetchThreadResult.A07);
                if (!((C2NJ) C1C7.A04(fbUserSession, 16774)).A0F(threadSummary)) {
                    c101144nsA05.A03(threadSummary.A0c, ImmutableList.m411of((Object) threadSummary.A0i));
                }
                c101144nsA05.A02.A09(fbUserSession, threadSummary.A0i, C101144ns.__redex_internal_original_name);
            }
            h97A04.close();
            return operationResultBQf;
        } catch (Throwable th) {
            try {
                h97A04.close();
                throw th;
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                throw th;
            }
        }
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0r(C4G0 c4g0, C1NL c1nl) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        H97 h97A04 = AbstractC32168F3i.A04(c1nl, this);
        try {
            OperationResult operationResultBQf = c4g0.BQf(c1nl);
            SaveDraftParams saveDraftParams = (SaveDraftParams) c1nl.A00.getParcelable(C18M.A00(2097));
            C101144ns c101144nsA05 = AbstractC32168F3i.A05(this);
            ThreadKey threadKey = saveDraftParams.A01;
            MessageDraft messageDraft = saveDraftParams.A00;
            C101074nl c101074nl = c101144nsA05.A03;
            ThreadSummary threadSummaryBJ9 = c101074nl.BJ9(threadKey);
            if (threadSummaryBJ9 != null) {
                c101074nl.A0b(messageDraft, threadSummaryBJ9);
                c101144nsA05.A02.A09(c101144nsA05.A00, threadKey, C101144ns.__redex_internal_original_name);
            }
            h97A04.close();
            return operationResultBQf;
        } catch (Throwable th) {
            try {
                h97A04.close();
                throw th;
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                throw th;
            }
        }
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0s(C4G0 c4g0, C1NL c1nl) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Attachment attachment;
        EphemeralMediaData ephemeralMediaData;
        Bundle bundle = c1nl.A00;
        ArrayList<String> stringArrayList = bundle.getStringArrayList("updated_attachments_list");
        ThreadKey threadKeyA0a = AbstractC22352AkD.A0a(bundle, "thread_key");
        String string = bundle.getString("updated_view_state");
        if (!C0DB.A01(stringArrayList) && threadKeyA0a != null && string != null) {
            EphemeralMediaState ephemeralMediaStateA00 = EphemeralMediaState.A00(string);
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            Iterator<String> it = stringArrayList.iterator();
            while (it.hasNext()) {
                Message messageAz9 = this.A0F.Az9(threadKeyA0a, AnonymousClass001.A0h(it));
                if (messageAz9 != null) {
                    builderA0x.add((Object) messageAz9);
                }
            }
            ImmutableList immutableListBuild = builderA0x.build();
            C24750yX.A0G(immutableListBuild, 0);
            ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
            Iterator<E> it2 = immutableListBuild.iterator();
            while (it2.hasNext()) {
                ImmutableList immutableList = AbstractC93734aB.A0h(it2).A10;
                if (immutableList != null && !immutableList.isEmpty() && (ephemeralMediaData = (attachment = (Attachment) AbstractC93744aC.A0g(immutableList, 0)).A06) != null) {
                    EphemeralMediaState ephemeralMediaState = ephemeralMediaData.A01;
                    C24750yX.A0C(ephemeralMediaState);
                    if (ephemeralMediaState != ephemeralMediaStateA00 && ((EphemeralMediaState.UNSEEN == ephemeralMediaState && EphemeralMediaState.SEEN == ephemeralMediaStateA00) || EphemeralMediaState.EXPIRED == ephemeralMediaStateA00)) {
                        C54982cl c54982cl = new C54982cl(attachment);
                        c54982cl.A06 = new EphemeralMediaData(ephemeralMediaStateA00, ephemeralMediaData.A02, ephemeralMediaData.A00);
                        builderA0x2.add((Object) new Attachment(c54982cl));
                    }
                }
            }
            ImmutableList immutableListA01 = C1C4.A01(builderA0x2);
            if (C0DB.A00(immutableListA01)) {
                C101144ns c101144nsA05 = AbstractC32168F3i.A05(this);
                C4GG it3 = immutableListA01.iterator();
                while (it3.hasNext()) {
                    Attachment attachment2 = (Attachment) it3.next();
                    c101144nsA05.A00(attachment2, attachment2.A0M);
                }
                c4g0.BQf(c1nl);
                return OperationResult.A06("ephemeral_media_view_state_updated", new Pair("thread_key", threadKeyA0a));
            }
        }
        return c4g0.BQf(c1nl);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0t(C4G0 c4g0, C1NL c1nl) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        UpdateFolderCountsResult updateFolderCountsResult;
        H97 h97A04 = AbstractC32168F3i.A04(c1nl, this);
        try {
            OperationResult operationResultBQf = c4g0.BQf(c1nl);
            if (operationResultBQf == null || !operationResultBQf.success || (updateFolderCountsResult = (UpdateFolderCountsResult) operationResultBQf.A0A()) == null) {
                h97A04.close();
                return null;
            }
            UpdateFolderCountsParams updateFolderCountsParams = (UpdateFolderCountsParams) c1nl.A00.getParcelable("updateFolderCountsParams");
            C101144ns c101144nsA05 = AbstractC32168F3i.A05(this);
            EnumC28011By enumC28011By = updateFolderCountsParams.A02;
            c101144nsA05.A03.A0X(updateFolderCountsResult.A00, enumC28011By);
            c101144nsA05.A02.A0E(enumC28011By);
            h97A04.close();
            return operationResultBQf;
        } catch (Throwable th) {
            try {
                h97A04.close();
                throw th;
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                throw th;
            }
        }
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0u(C4G0 c4g0, C1NL c1nl) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        MessagesCollection messagesCollectionBJ1;
        int iIndexOf;
        OperationResult operationResultBQf = c4g0.BQf(c1nl);
        Bundle bundle = c1nl.A00;
        String string = bundle.getString("messageId");
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("overlays");
        C101074nl c101074nl = AbstractC32168F3i.A05(this).A03;
        C101104no c101104noA05 = C101074nl.A05(c101074nl);
        try {
            C101124nq c101124nq = c101074nl.A0A;
            Message messageA02 = c101124nq.A02(string);
            if (messageA02 != null && (messagesCollectionBJ1 = c101074nl.BJ1(messageA02.A0V)) != null && (iIndexOf = messagesCollectionBJ1.A01.indexOf(messageA02)) != -1) {
                C5QF c5qfA0k = ECF.A0k(messageA02);
                c5qfA0k.A15 = ImmutableList.copyOf((Collection) parcelableArrayList);
                ECL.A0M(c101124nq, AbstractC93734aB.A0g(c5qfA0k), messagesCollectionBJ1, iIndexOf);
            }
            if (c101104noA05 != null) {
                c101104noA05.close();
            }
            Message messageAz9 = this.A0F.Az9(null, string);
            if (messageAz9 != null) {
                ECF.A0e(this.A07).A09(this.A01, messageAz9.A0V, "CacheServiceHandler.handleUpdateMontageInteractiveFeedbackOverlays");
            }
            return operationResultBQf;
        } catch (Throwable th) {
            if (c101104noA05 != null) {
                try {
                    c101104noA05.close();
                    throw th;
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    throw th;
                }
            }
            throw th;
        }
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0v(C4G0 c4g0, C1NL c1nl) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ThreadSummary threadSummary;
        H97 h97A04 = AbstractC32168F3i.A04(c1nl, this);
        try {
            OperationResult operationResultBQf = c4g0.BQf(c1nl);
            FetchThreadResult fetchThreadResult = (FetchThreadResult) operationResultBQf.A0A();
            if (fetchThreadResult != null && (threadSummary = fetchThreadResult.A05) != null) {
                ECK.A1T(this.A02, threadSummary);
                ECF.A0e(this.A07).A09(this.A01, threadSummary.A0i, "CacheServiceHandler.handleUpdateOptimisticGroupThreadState");
            }
            h97A04.close();
            return operationResultBQf;
        } catch (Throwable th) {
            try {
                h97A04.close();
                throw th;
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                throw th;
            }
        }
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0w(C4G0 c4g0, C1NL c1nl) {
        return c4g0.BQf(c1nl);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0y(C4G0 c4g0, C1NL c1nl) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        OperationResult operationResultBQf = c4g0.BQf(c1nl);
        UpdateVanishingModePairedTimestampResult updateVanishingModePairedTimestampResult = (UpdateVanishingModePairedTimestampResult) operationResultBQf.A0A();
        if (updateVanishingModePairedTimestampResult != null) {
            C101144ns c101144nsA05 = AbstractC32168F3i.A05(this);
            ThreadSummary threadSummary = updateVanishingModePairedTimestampResult.A00;
            c101144nsA05.A03.A0c(threadSummary);
            ECF.A0e(this.A07).A09(this.A01, threadSummary.A0i, "CacheServiceHandler.handleUpdatedVanishingModePairedTimestamp");
        }
        return operationResultBQf;
    }
}
