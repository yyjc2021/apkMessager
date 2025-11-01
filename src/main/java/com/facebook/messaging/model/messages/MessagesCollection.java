package com.facebook.messaging.model.messages;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import java.util.Collection;
import p000X.AbstractC10760Rg;
import p000X.AbstractC93734aB;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C186178pZ;
import p000X.C18960nH;
import p000X.C18O;
import p000X.C2A7;
import p000X.C4GG;
import p000X.C4IA;
import p000X.C51T;
import p000X.C5T1;

/* loaded from: classes4.dex */
public final class MessagesCollection implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C186178pZ(29);
    public final ThreadKey A00;
    public final ImmutableList A01;
    public final boolean A02;
    public final boolean A03;
    public final boolean A04;

    public MessagesCollection(C5T1 c5t1) {
        ImmutableList immutableListA03;
        ThreadKey threadKey = c5t1.A00;
        this.A00 = threadKey;
        ImmutableList immutableList = c5t1.A01;
        this.A01 = immutableList;
        this.A02 = c5t1.A03;
        this.A03 = c5t1.A04;
        this.A04 = c5t1.A05;
        if (threadKey == null) {
            C18960nH.A0G("MessagesCollection", "Null thread key");
        }
        if (!c5t1.A02 || (immutableListA03 = A03(immutableList)) == null) {
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("[");
        C4GG it = immutableListA03.iterator();
        while (it.hasNext()) {
            sbA0k.append(C4IA.A02(AbstractC93734aB.A0h(it)));
        }
        C18960nH.A0G("MessagesCollection", AbstractC10760Rg.A0Z("Thread messages were not in order, messages=", AnonymousClass001.A0e("]", sbA0k)));
    }

    public static C5T1 A00(MessagesCollection messagesCollection) {
        C5T1 c5t1 = new C5T1();
        c5t1.A00 = messagesCollection.A00;
        c5t1.A01(messagesCollection.A01);
        c5t1.A03 = messagesCollection.A02;
        c5t1.A04 = messagesCollection.A03;
        c5t1.A05 = messagesCollection.A04;
        return c5t1;
    }

    public static MessagesCollection A01(Message message) {
        C5T1 c5t1 = new C5T1();
        c5t1.A00 = message.A0V;
        c5t1.A01(ImmutableList.m411of((Object) message));
        c5t1.A03 = false;
        c5t1.A05 = false;
        return new MessagesCollection(c5t1);
    }

    @NeverInline
    public static MessagesCollection A02(ThreadKey threadKey) {
        C5T1 c5t1 = new C5T1();
        c5t1.A00 = threadKey;
        c5t1.A01(ImmutableList.m410of());
        c5t1.A03 = true;
        c5t1.A05 = false;
        return new MessagesCollection(c5t1);
    }

    public static ImmutableList A03(ImmutableList immutableList) {
        int size = immutableList.size();
        long j = Long.MAX_VALUE;
        long jA00 = Long.MAX_VALUE;
        Message message = null;
        for (int i = 0; i < size; i++) {
            Message messageA0i = AbstractC93734aB.A0i(immutableList, i);
            if (!messageA0i.A2C) {
                if (messageA0i.A05 > j && C2A7.A00(messageA0i) > jA00) {
                    ImmutableList.Builder builder = ImmutableList.builder();
                    Preconditions.checkNotNull(message, "moreRecentMessage cannot be null because the if condition is always false for the first loop");
                    builder.add((Object) message);
                    builder.add((Object) messageA0i);
                    int i2 = i + 1;
                    if (i2 < size) {
                        builder.add(immutableList.get(i2));
                    }
                    return builder.build();
                }
                j = messageA0i.A05;
                jA00 = C2A7.A00(messageA0i);
                message = messageA0i;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Message A04() {
        ImmutableList immutableList = this.A01;
        if (immutableList.isEmpty()) {
            return null;
        }
        return (Message) immutableList.get(0);
    }

    public Message A05() {
        ImmutableList immutableList = this.A01;
        if (immutableList.isEmpty()) {
            return null;
        }
        return AbstractC93734aB.A0i(immutableList, immutableList.size() - 1);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                MessagesCollection messagesCollection = (MessagesCollection) obj;
                if (this.A02 != messagesCollection.A02 || this.A03 != messagesCollection.A03 || this.A04 != messagesCollection.A04 || !Objects.equal(this.A00, messagesCollection.A00) || !Objects.equal(this.A01, messagesCollection.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A00, this.A01, Boolean.valueOf(this.A02), Boolean.valueOf(this.A03), Boolean.valueOf(this.A04)});
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("[\n");
        ImmutableList immutableList = this.A01;
        int iMin = Math.min(immutableList.size(), 10) - 1;
        int i = 0;
        while (i < iMin) {
            AbstractC93764aE.A17(C4IA.A02(AbstractC93734aB.A0i(immutableList, i)), "\n", sbA0k);
            i++;
        }
        int iMin2 = Math.min(immutableList.size(), 50) - 1;
        while (i < iMin2) {
            Message messageA0i = AbstractC93734aB.A0i(immutableList, i);
            sbA0k.append(AbstractC10760Rg.A0v(messageA0i.A1f, " ", "\n", messageA0i.A05));
            i++;
        }
        if ((immutableList.size() - i) - 1 > 0) {
            sbA0k.append(AbstractC10760Rg.A0D((immutableList.size() - i) - 1, " more...\n"));
        }
        if (!immutableList.isEmpty()) {
            AbstractC93764aE.A17(C4IA.A02(AbstractC93734aB.A0i(immutableList, immutableList.size() - 1)), "\n", sbA0k);
        }
        sbA0k.append("]");
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("threadKey", this.A00);
        stringHelper.add("includesFirstMessageInThread", this.A02);
        stringHelper.add("includesLastMessageInThread", this.A03);
        stringHelper.add("numberOfMessages", immutableList.size());
        stringHelper.add("messages", sbA0k.toString());
        return stringHelper.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A00, i);
        parcel.writeTypedList(this.A01);
        parcel.writeInt(this.A02 ? 1 : 0);
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeInt(this.A04 ? 1 : 0);
    }

    public MessagesCollection(Parcel parcel) {
        this.A00 = (ThreadKey) C18O.A07(parcel, ThreadKey.class);
        this.A01 = ImmutableList.copyOf((Collection) parcel.createTypedArrayList(Message.CREATOR));
        this.A02 = C51T.A0L(parcel);
        this.A03 = C51T.A0L(parcel);
        this.A04 = C51T.A0L(parcel);
    }
}
