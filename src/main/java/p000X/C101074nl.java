package p000X;

import android.content.Context;
import android.os.Parcelable;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.folders.FolderCounts;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessageDraft;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.messages.Publicity;
import com.facebook.messaging.model.send.SendError;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.MontageThreadPreview;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.model.threads.ThreadsCollection;
import com.facebook.messaging.montage.model.montagemetadata.MontageMetadata;
import com.facebook.messaging.pinnedmessages.model.PinnedMessageMetadata;
import com.facebook.messaging.service.model.MarkThreadFields;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.user.model.User;
import com.google.common.base.Objects;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: X.4nl */
/* loaded from: classes4.dex */
public final class C101074nl implements InterfaceC90534Kk {
    public final Context A00;
    public final C0SJ A01;
    public final C0SJ A02;
    public final C0SJ A03;
    public final FbUserSession A04;
    public final C0M4 A05;
    public final C0M4 A06;
    public final C0M4 A08;
    public final C101134nr A09;
    public final C101124nq A0A;
    public final C101124nq A0B;
    public final C101114np A0C;
    public final EnumC101064nk A0D;
    public final C101094nn A0E;
    public final C101084nm A0F;
    public final C0M4 A0G;
    public final C101034ng A0I;
    public final C0M4 A07 = new C271818c(49388);
    public final C0M4 A0H = new C271818c(16759);

    public C101074nl(Context context, FbUserSession fbUserSession, EnumC101064nk enumC101064nk) {
        C271818c c271818c = new C271818c(65727);
        this.A05 = c271818c;
        this.A06 = new C271818c(49388);
        this.A0G = new C271918d(66045);
        this.A04 = fbUserSession;
        this.A00 = context;
        C101084nm c101084nm = (C101084nm) C272118f.A01(49187);
        this.A08 = new C27801Bb(context, 68048);
        this.A0D = enumC101064nk;
        C101094nn c101094nn = new C101094nn();
        this.A0E = c101094nn;
        this.A02 = new C0SJ(0);
        this.A01 = new C0SJ(0);
        this.A03 = new C0SJ(0);
        this.A0C = new C101114np((C1CI) C272118f.A01(16424), c101094nn, c101084nm);
        this.A0I = (C101034ng) C1C7.A04(fbUserSession, 49183);
        this.A0A = new C101124nq(c271818c, c101094nn, c101084nm, ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36319308606880946L));
        this.A0B = new C101124nq(c271818c, c101094nn, c101084nm, false);
        this.A0F = c101084nm;
        this.A09 = new C101134nr(c101094nn);
    }

    public static C56B A00(C101074nl c101074nl, EnumC28011By enumC28011By) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C101094nn c101094nn = c101074nl.A0E;
        C101104no c101104noA00 = c101094nn.A00();
        try {
            C56B c56bA01 = A01(c101074nl, enumC28011By);
            if (c56bA01 == null) {
                c56bA01 = new C56B(c101094nn, enumC28011By, null);
                Preconditions.checkNotNull(enumC28011By, "folder name cannot not be null");
                c101074nl.A02.put(enumC28011By, c56bA01);
            }
            if (c101104noA00 != null) {
                c101104noA00.close();
            }
            return c56bA01;
        } catch (Throwable th) {
            if (c101104noA00 != null) {
                try {
                    c101104noA00.close();
                    throw th;
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    throw th;
                }
            }
            throw th;
        }
    }

    public static C56B A01(C101074nl c101074nl, EnumC28011By enumC28011By) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C101104no c101104noA00 = c101074nl.A0E.A00();
        try {
            C56B c56b = (C56B) c101074nl.A02.get(enumC28011By);
            if (c101104noA00 != null) {
                c101104noA00.close();
            }
            return c56b;
        } catch (Throwable th) {
            if (c101104noA00 != null) {
                try {
                    c101104noA00.close();
                    throw th;
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    throw th;
                }
            }
            throw th;
        }
    }

    public static C56B A02(C101074nl c101074nl, ThreadKey threadKey) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C101094nn c101094nn = c101074nl.A0E;
        C101104no c101104noA00 = c101094nn.A00();
        try {
            C56B c56bA03 = A03(c101074nl, threadKey);
            if (c56bA03 == null) {
                c56bA03 = new C56B(c101094nn, null, threadKey);
                c101074nl.A01.put(threadKey, c56bA03);
            }
            if (c101104noA00 != null) {
                c101104noA00.close();
            }
            return c56bA03;
        } catch (Throwable th) {
            if (c101104noA00 != null) {
                try {
                    c101104noA00.close();
                    throw th;
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    throw th;
                }
            }
            throw th;
        }
    }

    public static C56B A03(C101074nl c101074nl, ThreadKey threadKey) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C101104no c101104noA05 = A05(c101074nl);
        try {
            C56B c56b = (C56B) c101074nl.A01.get(threadKey);
            if (c101104noA05 != null) {
                c101104noA05.close();
            }
            return c56b;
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

    public static C101134nr A04(C101074nl c101074nl, EnumC57382hd enumC57382hd) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C101094nn c101094nn = c101074nl.A0E;
        C101104no c101104noA00 = c101094nn.A00();
        try {
            C0SJ c0sj = c101074nl.A03;
            C101134nr c101134nr = (C101134nr) c0sj.get(enumC57382hd);
            if (c101134nr == null) {
                c101134nr = new C101134nr(c101094nn);
                c0sj.put(enumC57382hd, c101134nr);
            }
            if (c101104noA00 != null) {
                c101104noA00.close();
            }
            return c101134nr;
        } catch (Throwable th) {
            if (c101104noA00 != null) {
                try {
                    c101104noA00.close();
                    throw th;
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    throw th;
                }
            }
            throw th;
        }
    }

    public static C101104no A05(C101074nl c101074nl) {
        return c101074nl.A0E.A00();
    }

    public static MessagesCollection A06(Message message, MessagesCollection messagesCollection, int i) {
        Object[] array = messagesCollection.A01.toArray(new Message[0]);
        array[i] = message;
        C5T1 c5t1 = new C5T1();
        c5t1.A00 = messagesCollection.A00;
        c5t1.A01(ImmutableList.copyOf(array));
        c5t1.A03 = messagesCollection.A02;
        c5t1.A04 = messagesCollection.A03;
        c5t1.A02 = true;
        return new MessagesCollection(c5t1);
    }

    public static ThreadSummary A07(C101074nl c101074nl, ThreadKey threadKey) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C101104no c101104noA05 = A05(c101074nl);
        try {
            C56B c56bA01 = A01(c101074nl, EnumC28011By.A0M);
            if (c56bA01 != null) {
                c56bA01.A06.A01();
                Iterator itA11 = AnonymousClass001.A11(c56bA01.A05);
                while (itA11.hasNext()) {
                    ThreadSummary threadSummary = (ThreadSummary) itA11.next();
                    if (ThreadKey.A0q(threadSummary.A0i) && threadKey.equals(threadSummary.A0f)) {
                        if (c101104noA05 != null) {
                            c101104noA05.close();
                        }
                        return threadSummary;
                    }
                }
            }
            if (c101104noA05 == null) {
                return null;
            }
            c101104noA05.close();
            return null;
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

    public static ThreadSummary A08(C101074nl c101074nl, MontageThreadPreview montageThreadPreview, InterfaceC89344Er interfaceC89344Er) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C2MQ c2mq = new C2MQ(interfaceC89344Er);
        String str = montageThreadPreview.A06;
        C24750yX.A0G(str, 0);
        C2A9 c2a9 = montageThreadPreview.A02;
        long j = montageThreadPreview.A00;
        Attachment attachment = montageThreadPreview.A01;
        String str2 = montageThreadPreview.A07;
        String str3 = montageThreadPreview.A08;
        c2mq.A0m = new MontageThreadPreview(attachment, c2a9, montageThreadPreview.A03, montageThreadPreview.A04, montageThreadPreview.A05, str, str2, str3, j);
        ThreadSummary threadSummary = new ThreadSummary(c2mq);
        A0K(c101074nl, threadSummary.A0c, threadSummary.A0g, threadSummary);
        return threadSummary;
    }

    private ThreadSummary A09(MessagesCollection messagesCollection, ThreadSummary threadSummary) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (threadSummary.A0c != EnumC28011By.A0Q) {
            return threadSummary;
        }
        MontageThreadPreview montageThreadPreviewA09 = ((C6GH) this.A08.get()).A09(messagesCollection.A01);
        C2MQ c2mq = new C2MQ(threadSummary);
        c2mq.A0m = montageThreadPreviewA09;
        ThreadSummary threadSummary2 = new ThreadSummary(c2mq);
        A0K(this, threadSummary2.A0c, threadSummary2.A0g, threadSummary2);
        return threadSummary2;
    }

    private ImmutableList A0A(EnumC28011By enumC28011By, ThreadKey threadKey) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C56B c56bA03;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C101104no c101104noA05 = A05(this);
        if (enumC28011By != null) {
            try {
                C56B c56bA01 = A01(this, enumC28011By);
                if (c56bA01 != null) {
                    arrayListA0t.add(c56bA01);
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
        if (threadKey != null && (c56bA03 = A03(this, threadKey)) != null) {
            arrayListA0t.add(c56bA03);
        }
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0t);
        if (c101104noA05 != null) {
            c101104noA05.close();
        }
        return immutableListCopyOf;
    }

    private void A0B() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C101104no c101104noA05 = A05(this);
        try {
            C0SJ c0sj = this.A02;
            int size = c0sj.size();
            for (int i = 0; i < size; i++) {
                C56B c56b = (C56B) c0sj.A06(i);
                Preconditions.checkNotNull(c56b);
                c56b.A06.A01();
                c56b.A04 = false;
                C101084nm c101084nm = this.A0F;
                EnumC28011By enumC28011By = c56b.A07;
                synchronized (c101084nm) {
                    if (enumC28011By != null) {
                        if (AbstractC93764aE.A1F() && enumC28011By == EnumC28011By.A0M && AbstractC93764aE.A1E()) {
                            C101084nm.A04(C101084nm.A01(null, c101084nm, null, "markAllThreadListsStaleInCache", enumC28011By.toString()), c101084nm);
                        }
                    }
                }
            }
            C0SJ c0sj2 = this.A01;
            int size2 = c0sj2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                C56B c56b2 = (C56B) c0sj2.A06(i2);
                Preconditions.checkNotNull(c56b2);
                c56b2.A06.A01();
                c56b2.A04 = false;
            }
            C0SJ c0sj3 = this.A03;
            int size3 = c0sj3.size();
            for (int i3 = 0; i3 < size3; i3++) {
                C101134nr c101134nr = (C101134nr) c0sj3.A06(i3);
                Preconditions.checkNotNull(c101134nr);
                c101134nr.A03.A01();
                c101134nr.A02 = false;
            }
            C101134nr c101134nr2 = this.A09;
            c101134nr2.A03.A01();
            c101134nr2.A02 = false;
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

    public static void A0C(C101134nr c101134nr, C101074nl c101074nl, ThreadsCollection threadsCollection) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C101104no c101104noA05 = A05(c101074nl);
        try {
            ImmutableList immutableList = threadsCollection.A01;
            c101074nl.A0T(immutableList);
            C36721iF c36721iF = new C36721iF(C2PF.A02, immutableList);
            boolean z = threadsCollection.A02;
            C101094nn c101094nn = c101134nr.A03;
            c101094nn.A01();
            LinkedHashSet linkedHashSet = c101134nr.A00;
            if (linkedHashSet == null) {
                c101134nr.A00 = new LinkedHashSet(c36721iF);
            } else {
                linkedHashSet.addAll(c36721iF);
            }
            if (!c101134nr.A01) {
                c101134nr.A01 = z;
            }
            c101094nn.A01();
            c101134nr.A02 = true;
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

    public static void A0D(C101134nr c101134nr, C101074nl c101074nl, ThreadsCollection threadsCollection) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C101104no c101104noA05 = A05(c101074nl);
        try {
            ImmutableList immutableList = threadsCollection.A01;
            c101074nl.A0T(immutableList);
            C36721iF c36721iF = new C36721iF(C2PF.A02, immutableList);
            boolean z = threadsCollection.A02;
            C101094nn c101094nn = c101134nr.A03;
            c101094nn.A01();
            c101134nr.A00 = new LinkedHashSet(c36721iF);
            c101134nr.A01 = z;
            c101094nn.A01();
            c101134nr.A02 = true;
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

    public static void A0E(C101124nq c101124nq, C101074nl c101074nl, MessagesCollection messagesCollection) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C101104no c101104noA05 = A05(c101074nl);
        try {
            ThreadKey threadKey = messagesCollection.A00;
            A0N(c101074nl, threadKey);
            MessagesCollection messagesCollectionA03 = c101124nq.A03(threadKey);
            if (messagesCollectionA03 != null) {
                ImmutableList immutableList = messagesCollectionA03.A01;
                if (!immutableList.isEmpty()) {
                    MessagesCollection messagesCollectionA00 = C100864nP.A00(messagesCollectionA03, messagesCollection, (C100864nP) c101074nl.A06.get(), true);
                    if (immutableList.size() != messagesCollectionA00.A01.size()) {
                        c101124nq.A03.A01();
                        if (threadKey != null) {
                            C4GG it = messagesCollection.A01.iterator();
                            while (it.hasNext()) {
                                Message messageA0h = AbstractC93734aB.A0h(it);
                                String str = messageA0h.A1f;
                                if (str != null) {
                                    C0SJ c0sj = c101124nq.A00;
                                    if (!c0sj.containsKey(str)) {
                                        c0sj.put(str, messageA0h);
                                    }
                                }
                            }
                            c101124nq.A01.put(threadKey, messagesCollectionA00);
                            C101084nm c101084nm = c101124nq.A04;
                            synchronized (c101084nm) {
                                C101084nm.A05(c101084nm, messagesCollectionA00, "addMessagesIntoCache");
                            }
                        }
                        ThreadSummary threadSummaryA01 = c101074nl.A0C.A01(threadKey);
                        if (threadSummaryA01 == null) {
                            c101074nl.A0B();
                        } else {
                            c101074nl.A09(messagesCollection, threadSummaryA01);
                        }
                        c101074nl.A0Q(messagesCollection);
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

    public static void A0F(C101124nq c101124nq, C101074nl c101074nl, MessagesCollection messagesCollection, ThreadKey threadKey, Set set) {
        A0N(c101074nl, threadKey);
        if (messagesCollection != null) {
            User userA0Y = C18P.A0Y();
            ImmutableList.Builder builder = ImmutableList.builder();
            C4GG it = messagesCollection.A01.iterator();
            while (it.hasNext()) {
                Message messageA0h = AbstractC93734aB.A0h(it);
                if (!set.contains(messageA0h.A1f)) {
                    builder.add((Object) messageA0h);
                }
            }
            C5T1 c5t1A00 = MessagesCollection.A00(messagesCollection);
            c5t1A00.A01(builder.build());
            c5t1A00.A02 = true;
            c101124nq.A06(new MessagesCollection(c5t1A00), userA0Y, true, false);
            C101084nm c101084nm = c101074nl.A0F;
            String strA0Z = AnonymousClass001.A0Z(set, "messageIdsToRemove: ", AnonymousClass001.A0k());
            synchronized (c101084nm) {
                if (AbstractC93764aE.A1F() && C101084nm.A06(threadKey) && AbstractC93764aE.A1E()) {
                    C101084nm.A04(C101084nm.A01(null, c101084nm, threadKey, "updateAfterDeletedMessages", strA0Z), c101084nm);
                }
            }
        }
    }

    public static void A0G(C101124nq c101124nq, C101074nl c101074nl, MessagesCollection messagesCollection, C4G6 c4g6, String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int iIndexOf;
        C101104no c101104noA05 = A05(c101074nl);
        try {
            Message messageA02 = c101124nq.A02(str);
            if (messageA02 != null && messagesCollection != null && (iIndexOf = messagesCollection.A01.indexOf(messageA02)) >= 0) {
                C5QF c5qf = new C5QF(messageA02);
                c5qf.A0C(c4g6);
                c101124nq.A06(A06(AbstractC93734aB.A0g(c5qf), messagesCollection, iIndexOf), C18P.A0Y(), false, false);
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

    /* JADX WARN: Code restructure failed: missing block: B:48:0x0040, code lost:
    
        if (r2 == null) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0042, code lost:
    
        r6.A06(r2, p000X.C18P.A0Y(), false, false);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0H(C101124nq c101124nq, C101074nl c101074nl, MessagesCollection messagesCollection, Map map) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (messagesCollection != null) {
            C101104no c101104noA05 = A05(c101074nl);
            try {
                Iterator itA12 = AnonymousClass001.A12(map);
                MessagesCollection messagesCollectionA06 = null;
                while (true) {
                    if (!itA12.hasNext()) {
                        break;
                    }
                    Message messageA02 = c101124nq.A02(AnonymousClass001.A0j(AnonymousClass001.A13(itA12)));
                    if (messageA02 != null) {
                        int iIndexOf = messagesCollection.A01.indexOf(messageA02);
                        if (iIndexOf == -1) {
                            break;
                        }
                        C5QF c5qf = new C5QF(messageA02);
                        c5qf.A0Z = (PinnedMessageMetadata) map.get(messageA02.A1f);
                        messagesCollectionA06 = A06(AbstractC93734aB.A0g(c5qf), messagesCollection, iIndexOf);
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
    }

    public static void A0I(C101124nq c101124nq, C101074nl c101074nl, MessagesCollection messagesCollection, boolean z) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C101104no c101104noA05 = A05(c101074nl);
        try {
            ThreadKey threadKey = messagesCollection.A00;
            A0N(c101074nl, threadKey);
            c101124nq.A06(messagesCollection, C18P.A0Y(), false, z);
            C101114np c101114np = c101074nl.A0C;
            c101114np.A00(threadKey).A01 = false;
            ThreadSummary threadSummaryA01 = c101114np.A01(threadKey);
            if (threadSummaryA01 == null) {
                c101074nl.A0B();
            } else {
                c101074nl.A09(messagesCollection, threadSummaryA01);
            }
            c101074nl.A0Q(messagesCollection);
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

    public static void A0J(C101074nl c101074nl, EnumC28011By enumC28011By, ThreadKey threadKey, ThreadKey threadKey2) {
        if (threadKey2 != null) {
            C4GG it = c101074nl.A0A(enumC28011By, threadKey).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                Preconditions.checkNotNull(next);
                C56B c56b = (C56B) next;
                c56b.A06.A01();
                c56b.A05.remove(threadKey2);
            }
            C101084nm c101084nm = c101074nl.A0F;
            synchronized (c101084nm) {
                AbstractC93744aC.A17(FbInjector.A00());
                if (AbstractC93764aE.A1F() && enumC28011By != null && enumC28011By == EnumC28011By.A0M && AbstractC93764aE.A1E()) {
                    C101084nm.A04(C101084nm.A01(null, c101084nm, threadKey2, "removeThreadFromFolderThreadListInCache", AbstractC10760Rg.A0k(AbstractC93744aC.A0u("folder: ", enumC28011By), ", parentThreadKey: ", threadKey != null ? threadKey.A0z() : "none")), c101084nm);
                }
            }
        }
    }

    public static void A0K(C101074nl c101074nl, EnumC28011By enumC28011By, ThreadKey threadKey, ThreadSummary threadSummary) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C56B c56bA03;
        C56B c56bA01;
        C101094nn c101094nn = c101074nl.A0E;
        C101104no c101104noA00 = c101094nn.A00();
        try {
            ThreadKey threadKey2 = threadSummary.A0i;
            A0N(c101074nl, threadKey2);
            C101114np c101114np = c101074nl.A0C;
            ThreadSummary threadSummaryA01 = c101114np.A01(threadKey2);
            if (C18960nH.A01.BYv(2)) {
                String strA07 = C2P5.A07(threadSummary);
                if (threadSummaryA01 != null) {
                    Objects.equal(strA07, C2P5.A07(threadSummaryA01));
                }
            }
            c101114np.A02(threadSummary, "updateThreadSummary");
            if (C18N.A1X(C1CO.A08(), 36326425367698533L)) {
                c101114np.A00(threadKey2).A01 = false;
            }
            C101104no c101104noA002 = c101094nn.A00();
            try {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                if (enumC28011By != null && (c56bA01 = A01(c101074nl, enumC28011By)) != null) {
                    arrayListA0t.add(c56bA01);
                }
                if (threadKey != null && (c56bA03 = A03(c101074nl, threadKey)) != null) {
                    arrayListA0t.add(c56bA03);
                }
                if (arrayListA0t.isEmpty()) {
                    if (enumC28011By != null) {
                        arrayListA0t.add(A00(c101074nl, enumC28011By));
                    }
                    if (threadKey != null) {
                        arrayListA0t.add(A02(c101074nl, threadKey));
                    }
                }
                ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0t);
                if (c101104noA002 != null) {
                    c101104noA002.close();
                }
                C4GG it = immutableListCopyOf.iterator();
                while (it.hasNext()) {
                    C56B c56b = (C56B) it.next();
                    Preconditions.checkNotNull(c56b);
                    c56b.A03(threadSummary);
                }
                c101074nl.A0S(threadKey2);
                if (c101104noA00 != null) {
                    c101104noA00.close();
                }
            } finally {
            }
        } catch (Throwable th) {
            if (c101104noA00 != null) {
                try {
                    c101104noA00.close();
                    throw th;
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    throw th;
                }
            }
            throw th;
        }
    }

    public static void A0L(C101074nl c101074nl, EnumC28011By enumC28011By, ThreadKey threadKey, ThreadsCollection threadsCollection, long j) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Preconditions.checkArgument(AnonymousClass001.A1T(enumC28011By) != AnonymousClass001.A1T(threadKey));
        C101104no c101104noA05 = A05(c101074nl);
        try {
            C56B c56bA02 = threadKey != null ? A02(c101074nl, threadKey) : A00(c101074nl, enumC28011By);
            C101094nn c101094nn = c56bA02.A06;
            c101094nn.A01();
            c56bA02.A05.clear();
            C4GG it = threadsCollection.A01.iterator();
            while (it.hasNext()) {
                ThreadSummary threadSummary = (ThreadSummary) it.next();
                ThreadKey threadKey2 = threadSummary.A0i;
                A0N(c101074nl, threadKey2);
                ThreadSummary threadSummaryBJ9 = c101074nl.BJ9(threadKey2);
                if (threadSummaryBJ9 != null) {
                    long j2 = threadSummary.A0L;
                    if (j2 != -1 && j2 < threadSummaryBJ9.A0L) {
                        c56bA02.A02(threadSummaryBJ9);
                    }
                }
                c56bA02.A02(threadSummary);
                A0K(c101074nl, enumC28011By, threadKey, threadSummary);
            }
            c101094nn.A01();
            c56bA02.A03 = true;
            c101094nn.A01();
            c56bA02.A04 = true;
            c101094nn.A01();
            c56bA02.A00 = j;
            C101114np c101114np = c101074nl.A0C;
            c101114np.A04.A01();
            C0SJ c0sj = c101114np.A01;
            int size = c0sj.size();
            for (int i = 0; i < size; i++) {
                C7Pq c7Pq = (C7Pq) c0sj.A06(i);
                if (c7Pq != null) {
                    c7Pq.A01 = false;
                }
            }
            boolean z = threadsCollection.A02;
            c101094nn.A01();
            c56bA02.A02 = z;
            c101074nl.A0F.A08(c56bA02.A07, c56bA02, "updateThreadList");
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

    /* JADX WARN: Removed duplicated region for block: B:100:0x0139 A[LOOP:0: B:98:0x0133->B:100:0x0139, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0M(C101074nl c101074nl, Message message, MessagesCollection messagesCollection, C34041G1k c34041G1k, Integer num, long j) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C101084nm c101084nm;
        String str;
        MessagesCollection messagesCollectionA00;
        C4GG it;
        User user;
        if (message != null) {
            ThreadKey threadKey = message.A0V;
            A0N(c101074nl, threadKey);
            C101114np c101114np = c101074nl.A0C;
            C7Pq c7PqA00 = c101114np.A00(threadKey);
            ThreadSummary threadSummaryA01 = c101114np.A01(threadKey);
            if (threadSummaryA01 == null) {
                c101074nl.A0B();
                c7PqA00.A01 = true;
                c101074nl.A0F.A0A(message, threadKey, "NullThreadSummary");
                return;
            }
            c101074nl.A0H.get();
            ImmutableSet immutableSet = C2A7.A07;
            boolean zEquals = Publicity.A02.equals(message.A06());
            C101124nq c101124nq = c101074nl.A0A;
            MessagesCollection messagesCollectionA03 = c101124nq.A03(threadKey);
            if (messagesCollectionA03 != null) {
                if (message.A2C) {
                    if (!zEquals) {
                        c101074nl.A0B();
                        c7PqA00.A01 = true;
                        c101084nm = c101074nl.A0F;
                        str = "NonAuthoritativeMessage";
                    }
                } else if (!zEquals && !message.A2C && j != threadSummaryA01.A0L + 1 && ((!C18P.A1Q(98331) || !C18N.A1X((InterfaceC88924Cq) C273418w.A0D(AbstractC93734aB.A0b()), 36323938588120027L)) && (messagesCollection == null || !((C100864nP) c101074nl.A07.get()).A01(messagesCollection, messagesCollectionA03)))) {
                    c101074nl.A0B();
                    c7PqA00.A01 = true;
                }
                MessagesCollection messagesCollectionA01 = messagesCollection;
                if (messagesCollection == null) {
                    messagesCollectionA01 = MessagesCollection.A01(message);
                }
                messagesCollectionA00 = C100864nP.A00(messagesCollectionA01, messagesCollectionA03, (C100864nP) c101074nl.A07.get(), false);
                if (C18960nH.A01.BYv(3) && (user = (User) AbstractC272018e.A05(66265)) != null && user.A1f) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append(c101074nl.A0D.logName);
                    sbA0k.append(" Merged messages:\n");
                    sbA0k.append("  New Message:\n");
                    A0R(MessagesCollection.A01(message), sbA0k, 1);
                    sbA0k.append("  Recent Messages:\n");
                    A0R(messagesCollection, sbA0k, 5);
                    sbA0k.append("  Loaded Messages:\n");
                    A0R(messagesCollectionA03, sbA0k, 5);
                    sbA0k.append("  Result:\n");
                    A0R(messagesCollectionA00, sbA0k, 8);
                }
                ThreadSummary threadSummaryA09 = c101074nl.A09(messagesCollectionA00, c101074nl.A0I.A03(message, messagesCollectionA00, threadSummaryA01, c34041G1k, num, j));
                ThreadSummary threadSummaryA012 = c101114np.A01(threadSummaryA01.A0i);
                if (C18960nH.A01.BYv(2)) {
                    String strA07 = C2P5.A07(threadSummaryA09);
                    if (threadSummaryA012 != null) {
                        Objects.equal(strA07, C2P5.A07(threadSummaryA012));
                    }
                }
                c101114np.A02(threadSummaryA09, "stitchInMessages");
                it = c101074nl.A0A(threadSummaryA09.A0c, threadSummaryA09.A0g).iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    Preconditions.checkNotNull(next);
                    ((C56B) next).A03(threadSummaryA09);
                }
                c101124nq.A06(messagesCollectionA00, (User) AbstractC272018e.A05(66265), false, false);
                if (threadKey != null) {
                    String str2 = message.A1f;
                    if (!Platform.stringIsNullOrEmpty(str2)) {
                        C101124nq c101124nq2 = c101074nl.A0B;
                        MessagesCollection messagesCollectionA032 = c101124nq2.A03(threadKey);
                        User user2 = (User) AbstractC272018e.A05(66265);
                        if (messagesCollectionA032 != null && c101124nq2.A02(str2) != null) {
                            c101124nq2.A06(C100864nP.A00(MessagesCollection.A01(message), messagesCollectionA032, (C100864nP) c101074nl.A06.get(), false), user2, false, false);
                        }
                    }
                }
                c101074nl.A0S(threadKey);
            }
            C5T1 c5t1 = new C5T1();
            c5t1.A00 = threadKey;
            c5t1.A01(ImmutableList.m410of());
            c5t1.A03 = false;
            c5t1.A02 = true;
            messagesCollectionA03 = new MessagesCollection(c5t1);
            c101074nl.A0B();
            c7PqA00.A01 = true;
            c101084nm = c101074nl.A0F;
            str = "NoMessages";
            c101084nm.A0A(message, threadKey, str);
            if (!zEquals) {
                c101074nl.A0B();
                c7PqA00.A01 = true;
            }
            MessagesCollection messagesCollectionA012 = messagesCollection;
            if (messagesCollection == null) {
            }
            messagesCollectionA00 = C100864nP.A00(messagesCollectionA012, messagesCollectionA03, (C100864nP) c101074nl.A07.get(), false);
            if (C18960nH.A01.BYv(3)) {
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                sbA0k2.append(c101074nl.A0D.logName);
                sbA0k2.append(" Merged messages:\n");
                sbA0k2.append("  New Message:\n");
                A0R(MessagesCollection.A01(message), sbA0k2, 1);
                sbA0k2.append("  Recent Messages:\n");
                A0R(messagesCollection, sbA0k2, 5);
                sbA0k2.append("  Loaded Messages:\n");
                A0R(messagesCollectionA03, sbA0k2, 5);
                sbA0k2.append("  Result:\n");
                A0R(messagesCollectionA00, sbA0k2, 8);
            }
            ThreadSummary threadSummaryA092 = c101074nl.A09(messagesCollectionA00, c101074nl.A0I.A03(message, messagesCollectionA00, threadSummaryA01, c34041G1k, num, j));
            ThreadSummary threadSummaryA0122 = c101114np.A01(threadSummaryA01.A0i);
            if (C18960nH.A01.BYv(2)) {
            }
            c101114np.A02(threadSummaryA092, "stitchInMessages");
            it = c101074nl.A0A(threadSummaryA092.A0c, threadSummaryA092.A0g).iterator();
            while (it.hasNext()) {
            }
            c101124nq.A06(messagesCollectionA00, (User) AbstractC272018e.A05(66265), false, false);
            if (threadKey != null) {
            }
            c101074nl.A0S(threadKey);
        }
    }

    public static void A0N(C101074nl c101074nl, ThreadKey threadKey) {
        if (threadKey != null) {
            EnumC101064nk enumC101064nk = EnumC101064nk.FACEBOOK;
            EnumC101064nk enumC101064nk2 = c101074nl.A0D;
            Preconditions.checkArgument(C18O.A1W(enumC101064nk2, enumC101064nk), "Tried to use %s in %s cache", threadKey, enumC101064nk2);
        }
    }

    public static void A0O(C101074nl c101074nl, ThreadKey threadKey) {
        C101114np c101114np = c101074nl.A0C;
        c101114np.A04.A01();
        LiveData liveData = (LiveData) c101114np.A02.remove(threadKey);
        AbstractC93764aE.A0i();
        C101084nm c101084nm = c101114np.A05;
        synchronized (c101084nm) {
            if (AbstractC93764aE.A1F() && C101084nm.A06(threadKey) && AbstractC93764aE.A1E()) {
                C101084nm.A04(C101084nm.A01(null, c101084nm, threadKey, AbstractC10760Rg.A0Z("removeThreadFromCache-", "removeThread"), null), c101084nm);
            }
        }
        if (liveData != null) {
            liveData.getValue();
        }
        c101074nl.A09.A00(threadKey);
        c101074nl.A0A.A04(threadKey);
        c101074nl.A0B.A04(threadKey);
        if (threadKey != null) {
            C0SJ c0sj = c101074nl.A03;
            int size = c0sj.size();
            for (int i = 0; i < size; i++) {
                ((C101134nr) c0sj.A06(i)).A00(threadKey);
            }
        }
    }

    public static void A0P(C101074nl c101074nl, C2MQ c2mq) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ThreadSummary threadSummary = new ThreadSummary(c2mq);
        A0K(c101074nl, threadSummary.A0c, threadSummary.A0g, threadSummary);
    }

    private void A0Q(MessagesCollection messagesCollection) {
        if (C18960nH.A01.BYv(2)) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("  ");
            sbA0k.append(this.A0D.logName);
            sbA0k.append(" Messages:\n");
            A0R(messagesCollection, sbA0k, 8);
        }
    }

    public static void A0R(MessagesCollection messagesCollection, StringBuilder sb, int i) {
        if (messagesCollection != null) {
            ImmutableList immutableList = messagesCollection.A01;
            if (!immutableList.isEmpty()) {
                for (int i2 = 0; i2 < i && i2 < immutableList.size(); i2++) {
                    Message messageA0i = AbstractC93734aB.A0i(immutableList, i2);
                    sb.append("   ");
                    AnonymousClass001.A1I(sb, C4IA.A02(messageA0i));
                }
                return;
            }
        }
        sb.append("    none\n");
    }

    private void A0S(ThreadKey threadKey) {
        if (threadKey.A1L() || threadKey.A1U()) {
            C101134nr c101134nr = this.A09;
            c101134nr.A03.A01();
            c101134nr.A02 = false;
        }
        C0SJ c0sj = this.A03;
        int size = c0sj.size();
        for (int i = 0; i < size; i++) {
            C101134nr c101134nr2 = (C101134nr) c0sj.A06(i);
            c101134nr2.A03.A01();
            c101134nr2.A02 = false;
        }
    }

    private void A0T(ImmutableList immutableList) {
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            A0N(this, ((ThreadSummary) it.next()).A0i);
        }
        C101114np c101114np = this.A0C;
        Iterator<E> it2 = immutableList.iterator();
        while (it2.hasNext()) {
            c101114np.A02((ThreadSummary) it2.next(), "addGroupThreads");
        }
    }

    public C82663sU A0U(ThreadKey threadKey) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        MontageThreadPreview montageThreadPreview;
        MontageMetadata montageMetadata;
        MontageThreadPreview montageThreadPreview2;
        MontageMetadata montageMetadata2;
        MontageMetadata montageMetadata3;
        C101104no c101104noA05 = A05(this);
        try {
            ThreadSummary threadSummaryA07 = A07(this, threadKey);
            ThreadKey threadKey2 = null;
            if (threadSummaryA07 != null && (montageThreadPreview2 = threadSummaryA07.A0m) != null && (montageMetadata2 = montageThreadPreview2.A04) != null && montageMetadata2.A0W && ((montageMetadata3 = A08(this, montageThreadPreview2, threadSummaryA07).A0m.A04) == null || !montageMetadata3.A0W)) {
                threadKey2 = threadSummaryA07.A0i;
            }
            ThreadSummary threadSummaryBJ9 = BJ9(threadKey);
            ThreadKey threadKey3 = null;
            if (threadSummaryBJ9 != null && threadSummaryBJ9.A0c == EnumC28011By.A0Q && (montageThreadPreview = threadSummaryBJ9.A0m) != null && (montageMetadata = montageThreadPreview.A04) != null && montageMetadata.A0W) {
                ThreadSummary threadSummaryA08 = A08(this, montageThreadPreview, threadSummaryBJ9);
                MontageMetadata montageMetadata4 = threadSummaryA08.A0m.A04;
                if (montageMetadata4 == null || !montageMetadata4.A0W) {
                    threadKey3 = threadSummaryA08.A0i;
                }
            }
            C82663sU c82663sU = new C82663sU(threadKey3, threadKey2);
            if (c101104noA05 != null) {
                c101104noA05.close();
            }
            return c82663sU;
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

    /* JADX WARN: Removed duplicated region for block: B:63:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MessagesCollection A0V(ThreadKey threadKey) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C101104no c101104noA05 = A05(this);
        try {
            ThreadSummary threadSummaryBJ9 = BJ9(threadKey);
            MessagesCollection messagesCollectionBJ1 = BJ1(threadKey);
            MessagesCollection messagesCollection = null;
            if (threadSummaryBJ9 != null && messagesCollectionBJ1 != null) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                Message messageA05 = messagesCollectionBJ1.A05();
                if (messageA05 == null || messageA05.A05 <= threadSummaryBJ9.A0C) {
                    C4GG it = messagesCollectionBJ1.A01.iterator();
                    while (it.hasNext()) {
                        Message messageA0h = AbstractC93734aB.A0h(it);
                        if (messageA0h.A05 > threadSummaryBJ9.A0C) {
                            arrayListA0t.add(messageA0h);
                        }
                    }
                    C5T1 c5t1 = new C5T1();
                    c5t1.A00 = threadKey;
                    c5t1.A01(ImmutableList.copyOf((Collection) arrayListA0t));
                    if (messagesCollectionBJ1.A02) {
                        boolean z = arrayListA0t.isEmpty() ? false : true;
                        c5t1.A03 = z;
                        messagesCollection = new MessagesCollection(c5t1);
                    }
                }
            }
            if (c101104noA05 != null) {
                c101104noA05.close();
            }
            return messagesCollection;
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

    public void A0W() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C101104no c101104noA05 = A05(this);
        try {
            C101114np c101114np = this.A0C;
            c101114np.A04.A01();
            c101114np.A02.clear();
            c101114np.A01.clear();
            c101114np.A00.clear();
            c101114np.A05.A0B(null, "clearThreadSummariesFromCache", null);
            this.A0A.A05();
            this.A0B.A05();
            C0SJ c0sj = this.A02;
            int size = c0sj.size();
            for (int i = 0; i < size; i++) {
                C56B c56b = (C56B) c0sj.A06(i);
                Preconditions.checkNotNull(c56b);
                c56b.A01();
            }
            c0sj.clear();
            C0SJ c0sj2 = this.A01;
            int size2 = c0sj2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                C56B c56b2 = (C56B) c0sj2.A06(i2);
                Preconditions.checkNotNull(c56b2);
                c56b2.A01();
            }
            c0sj2.clear();
            C0SJ c0sj3 = this.A03;
            int size3 = c0sj3.size();
            for (int i3 = 0; i3 < size3; i3++) {
                C101134nr c101134nr = (C101134nr) c0sj3.A06(i3);
                Preconditions.checkNotNull(c101134nr);
                c101134nr.A03.A01();
                c101134nr.A00 = null;
                c101134nr.A02 = false;
                c101134nr.A01 = false;
            }
            c0sj3.clear();
            C101134nr c101134nr2 = this.A09;
            c101134nr2.A03.A01();
            c101134nr2.A00 = null;
            c101134nr2.A02 = false;
            c101134nr2.A01 = false;
            C101084nm c101084nm = this.A0F;
            synchronized (c101084nm) {
                if (AbstractC93764aE.A1F() && AbstractC93764aE.A1E()) {
                    C101084nm.A04(C101084nm.A02(null, c101084nm, null, "cacheClearAll", null, true), c101084nm);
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

    public void A0X(FolderCounts folderCounts, EnumC28011By enumC28011By) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C101104no c101104noA05 = A05(this);
        try {
            C56B c56bA00 = A00(this, enumC28011By);
            c56bA00.A06.A01();
            if (folderCounts == null) {
                C18960nH.A0G("FolderCacheData", "Passed in null folder counts!");
                c56bA00.A01 = FolderCounts.A03;
            } else {
                c56bA00.A01 = folderCounts;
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

    public void A0Y(EnumC28011By enumC28011By, ImmutableList immutableList) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C101104no c101104noA05 = A05(this);
        try {
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                ThreadKey threadKey = (ThreadKey) it.next();
                A0N(this, threadKey);
                A0O(this, threadKey);
                A0J(this, enumC28011By, null, threadKey);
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

    public void A0Z(Message message, MessagesCollection messagesCollection, C34041G1k c34041G1k, long j) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C101104no c101104noA05 = A05(this);
        try {
            A0M(this, message, messagesCollection, c34041G1k, C0RG.A00, j);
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

    public void A0a(Message message, boolean z) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C101104no c101104noA05 = A05(this);
        try {
            ThreadKey threadKey = message.A0V;
            A0N(this, threadKey);
            C101124nq c101124nq = this.A0A;
            MessagesCollection messagesCollectionA03 = c101124nq.A03(threadKey);
            if (messagesCollectionA03 != null) {
                ImmutableList.Builder builder = ImmutableList.builder();
                C4GG it = messagesCollectionA03.A01.iterator();
                boolean z2 = false;
                while (it.hasNext()) {
                    Message messageA0h = AbstractC93734aB.A0h(it);
                    if (message.A1q.equals(messageA0h.A1q)) {
                        builder.add((Object) message);
                        z2 = true;
                    } else {
                        if (z && messageA0h.A04() == C2A9.A0M && Objects.equal(message.A0Q, messageA0h.A0Q)) {
                            C5QF c5qf = new C5QF(messageA0h);
                            c5qf.A05(C2A9.A0A);
                            GB0 gb0 = new GB0();
                            gb0.A02 = C5QL.EARLIER_MESSAGE_FROM_THREAD_FAILED;
                            SendError sendErrorA08 = message.A08();
                            gb0.A04 = sendErrorA08.A06;
                            gb0.A05 = sendErrorA08.A07;
                            gb0.A03 = sendErrorA08.A03;
                            gb0.A00(Integer.valueOf(sendErrorA08.A00));
                            c5qf.A07(new SendError(gb0));
                            messageA0h = AbstractC93734aB.A0g(c5qf);
                        }
                        builder.add((Object) messageA0h);
                    }
                }
                C5T1 c5t1A00 = MessagesCollection.A00(messagesCollectionA03);
                c5t1A00.A01(builder.build());
                c5t1A00.A02 = true;
                c101124nq.A06(new MessagesCollection(c5t1A00), C18P.A0Y(), false, false);
                if (!z2) {
                    A0M(this, message, null, C34041G1k.A02, C0RG.A00, -1L);
                }
                ThreadSummary threadSummaryBJ9 = BJ9(threadKey);
                if (threadSummaryBJ9 != null) {
                    C2MQ c2mq = new C2MQ(threadSummaryBJ9);
                    c2mq.A2B = true;
                    c2mq.A2A = true;
                    A0P(this, c2mq);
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

    public void A0b(MessageDraft messageDraft, ThreadSummary threadSummary) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C2MQ c2mq = new C2MQ(threadSummary);
        c2mq.A0d = messageDraft;
        if (messageDraft != null) {
            this.A0G.get();
        }
        c2mq.A0N = threadSummary.A0A;
        A0P(this, c2mq);
    }

    public void A0c(ThreadSummary threadSummary) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        A0K(this, threadSummary.A0c, threadSummary.A0g, threadSummary);
    }

    public void A0d(ThreadSummary threadSummary) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C101104no c101104noA05 = A05(this);
        try {
            ThreadSummary threadSummaryBJ9 = BJ9(threadSummary.A0i);
            if (threadSummaryBJ9 != null) {
                long j = threadSummary.A0C;
                long j2 = threadSummaryBJ9.A0C;
                if (j < j2) {
                    C2MQ c2mq = new C2MQ(threadSummary);
                    c2mq.A0C = j2;
                    threadSummary = new ThreadSummary(c2mq);
                }
            }
            A0K(this, threadSummary.A0c, threadSummary.A0g, threadSummary);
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

    /* JADX WARN: Multi-variable type inference failed */
    public void A0e(MarkThreadFields markThreadFields, long j) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        long j2;
        C101104no c101104noA05 = A05(this);
        try {
            ThreadKey threadKey = markThreadFields.A06;
            A0N(this, threadKey);
            boolean z = markThreadFields.A07;
            long j3 = 0;
            if (z) {
                j2 = 0;
                j3 = markThreadFields.A04;
            } else {
                j2 = 1;
            }
            ThreadSummary threadSummaryBJ9 = BJ9(threadKey);
            if (threadSummaryBJ9 == null || !z || j3 >= threadSummaryBJ9.A0C) {
                if (threadSummaryBJ9 != null) {
                    C2MQ c2mq = new C2MQ(threadSummaryBJ9);
                    c2mq.A0O = j2;
                    c2mq.A0C = j3;
                    c2mq.A0L = j != -1 ? j : threadSummaryBJ9.A0L;
                    A0P(this, c2mq);
                }
                C0SJ c0sj = this.A02;
                int size = c0sj.size();
                for (int i = 0; i < size; i++) {
                    C56B c56b = (C56B) c0sj.A06(i);
                    c56b.A06.A01();
                    ThreadSummary threadSummary = (ThreadSummary) c56b.A05.remove(threadKey);
                    if (threadSummary != null) {
                        C2MQ c2mq2 = new C2MQ(threadSummary);
                        c2mq2.A0O = j2;
                        c2mq2.A0C = j3;
                        c2mq2.A0L = j != -1 ? j : threadSummary.A0L;
                        ThreadSummary threadSummary2 = new ThreadSummary(c2mq2);
                        c56b.A02(threadSummary2);
                        C101084nm c101084nm = this.A0F;
                        EnumC28011By enumC28011By = c56b.A07;
                        synchronized (c101084nm) {
                            if (AbstractC93764aE.A1F() && enumC28011By != null && enumC28011By == EnumC28011By.A0M && AbstractC93764aE.A1E()) {
                                C101084nm.A04(C101084nm.A01(null, c101084nm, null, AbstractC10760Rg.A0Z("addThreadToFolderThreadListInCache-", "noteNewReadState"), C2P5.A07(threadSummary2)), c101084nm);
                            }
                        }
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

    /* JADX WARN: Removed duplicated region for block: B:29:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0f(ThreadKey threadKey) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        boolean z;
        C101104no c101104noA05 = A05(this);
        try {
            C56B c56bA03 = A03(this, threadKey);
            if (c56bA03 != null) {
                c56bA03.A06.A01();
                z = c56bA03.A04;
            }
            if (c101104noA05 != null) {
                c101104noA05.close();
            }
            return z;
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

    @Override // p000X.InterfaceC90534Kk
    public FolderCounts ApG(EnumC28011By enumC28011By) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        FolderCounts folderCounts;
        C101104no c101104noA05 = A05(this);
        try {
            C56B c56bA01 = A01(this, enumC28011By);
            if (c56bA01 != null) {
                c56bA01.A06.A01();
                folderCounts = c56bA01.A01;
            } else {
                folderCounts = FolderCounts.A03;
            }
            if (c101104noA05 != null) {
                c101104noA05.close();
            }
            return folderCounts;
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

    @Override // p000X.InterfaceC76373fA
    public Message Az9(ThreadKey threadKey, String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C101104no c101104noA05 = A05(this);
        try {
            Message messageA02 = this.A0A.A02(str);
            if (c101104noA05 != null) {
                c101104noA05.close();
            }
            return messageA02;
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

    @Override // p000X.InterfaceC90534Kk
    public ThreadsCollection BIz(EnumC28011By enumC28011By) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ThreadsCollection threadsCollection;
        C101104no c101104noA00 = this.A0E.A00();
        try {
            C56B c56bA01 = A01(this, enumC28011By);
            if (c56bA01 != null) {
                Parcelable.Creator creator = ThreadsCollection.CREATOR;
                C101094nn c101094nn = c56bA01.A06;
                c101094nn.A01();
                ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) c56bA01.A05.A01);
                c101094nn.A01();
                threadsCollection = new ThreadsCollection(immutableListCopyOf, c56bA01.A02);
            } else {
                Parcelable.Creator creator2 = ThreadsCollection.CREATOR;
                threadsCollection = new ThreadsCollection(ImmutableList.m410of(), false);
            }
            if (c101104noA00 != null) {
                c101104noA00.close();
            }
            return threadsCollection;
        } catch (Throwable th) {
            if (c101104noA00 != null) {
                try {
                    c101104noA00.close();
                    throw th;
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    throw th;
                }
            }
            throw th;
        }
    }

    @Override // p000X.InterfaceC90534Kk
    public long BJ0(EnumC28011By enumC28011By) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        long j;
        C101104no c101104noA05 = A05(this);
        try {
            C56B c56bA01 = A01(this, enumC28011By);
            if (c56bA01 != null) {
                c56bA01.A06.A01();
                j = c56bA01.A00;
            } else {
                j = -1;
            }
            if (c101104noA05 != null) {
                c101104noA05.close();
            }
            return j;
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

    @Override // p000X.InterfaceC76373fA
    public MessagesCollection BJ1(ThreadKey threadKey) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C101104no c101104noA05 = A05(this);
        try {
            A0N(this, threadKey);
            MessagesCollection messagesCollectionA03 = this.A0A.A03(threadKey);
            if (c101104noA05 != null) {
                c101104noA05.close();
            }
            return messagesCollectionA03;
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

    @Override // p000X.InterfaceC76373fA
    public MessagesCollection BJ2(ThreadKey threadKey) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C101104no c101104noA05 = A05(this);
        try {
            A0N(this, threadKey);
            MessagesCollection messagesCollectionA03 = this.A0B.A03(threadKey);
            if (c101104noA05 != null) {
                c101104noA05.close();
            }
            return messagesCollectionA03;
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

    @Override // p000X.InterfaceC90534Kk
    public ThreadSummary BJ9(ThreadKey threadKey) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C101104no c101104noA05 = A05(this);
        try {
            A0N(this, threadKey);
            ThreadSummary threadSummaryA01 = this.A0C.A01(threadKey);
            if (c101104noA05 != null) {
                c101104noA05.close();
            }
            return threadSummaryA01;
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

    @Override // p000X.InterfaceC76373fA
    public boolean BZE(Message message) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C101104no c101104noA05 = A05(this);
        try {
            ThreadKey threadKey = message.A0V;
            A0N(this, threadKey);
            ThreadSummary threadSummaryA01 = this.A0C.A01(threadKey);
            boolean z = false;
            if (threadSummaryA01 != null) {
                if (threadSummaryA01.A0C >= message.A05) {
                    z = true;
                }
            }
            if (c101104noA05 != null) {
                c101104noA05.close();
            }
            return z;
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

    /* JADX WARN: Removed duplicated region for block: B:29:0x0014  */
    @Override // p000X.InterfaceC90534Kk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean Bbs(EnumC28011By enumC28011By) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        boolean z;
        C101104no c101104noA05 = A05(this);
        try {
            C56B c56bA01 = A01(this, enumC28011By);
            if (c56bA01 != null) {
                c56bA01.A06.A01();
                z = c56bA01.A03;
            }
            if (c101104noA05 != null) {
                c101104noA05.close();
            }
            return z;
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

    /* JADX WARN: Removed duplicated region for block: B:29:0x0014  */
    @Override // p000X.InterfaceC90534Kk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean Bbt(EnumC28011By enumC28011By) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        boolean z;
        C101104no c101104noA05 = A05(this);
        try {
            C56B c56bA01 = A01(this, enumC28011By);
            if (c56bA01 != null) {
                c56bA01.A06.A01();
                z = c56bA01.A04;
            }
            if (c101104noA05 != null) {
                c101104noA05.close();
            }
            return z;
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

    /* JADX WARN: Removed duplicated region for block: B:44:0x001a  */
    @Override // p000X.InterfaceC90534Kk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean Bbv(ThreadKey threadKey, int i) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C101104no c101104noA05 = A05(this);
        try {
            A0N(this, threadKey);
            C101114np c101114np = this.A0C;
            ThreadSummary threadSummaryA01 = c101114np.A01(threadKey);
            C7Pq c7PqA00 = c101114np.A00(threadKey);
            boolean z = false;
            if (!c7PqA00.A01) {
                if (i != 0) {
                    MessagesCollection messagesCollectionA03 = this.A0A.A03(threadKey);
                    if (messagesCollectionA03 != null && threadSummaryA01 != null && (threadSummaryA01.A0c != EnumC28011By.A0Q || threadSummaryA01.A0m != null || ((C6GH) this.A08.get()).A08(messagesCollectionA03.A01) == null)) {
                        if (!messagesCollectionA03.A02) {
                            z = false;
                            if (i <= messagesCollectionA03.A01.size()) {
                                z = true;
                            }
                        }
                    }
                } else if (threadSummaryA01 != null) {
                    z = true;
                }
            }
            if (c101104noA05 != null) {
                c101104noA05.close();
            }
            return z;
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

    @Override // p000X.InterfaceC90534Kk
    public void Bla(MarkThreadFields markThreadFields) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        A0e(markThreadFields, -1L);
    }
}
