package p000X;

import com.facebook.messaging.composer.params.ComposerInitParamsSpec$ComposerLaunchSource;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.8df */
/* loaded from: classes5.dex */
public final class C180208df {
    public static volatile C60X A0A;
    public final MessagesCollection A00;
    public final ThreadKey A01;
    public final ThreadSummary A02;
    public final User A03;
    public final Capabilities A04;
    public final ImmutableList A05;
    public final boolean A06;
    public final ComposerInitParamsSpec$ComposerLaunchSource A07;
    public final C60X A08;
    public final Set A09;

    public C180208df(ComposerInitParamsSpec$ComposerLaunchSource composerInitParamsSpec$ComposerLaunchSource, MessagesCollection messagesCollection, ThreadKey threadKey, ThreadSummary threadSummary, User user, Capabilities capabilities, C60X c60x, ImmutableList immutableList, Set set, boolean z) {
        this.A05 = immutableList;
        this.A07 = composerInitParamsSpec$ComposerLaunchSource;
        this.A00 = messagesCollection;
        this.A03 = user;
        this.A06 = z;
        this.A04 = capabilities;
        this.A01 = threadKey;
        this.A02 = threadSummary;
        this.A08 = c60x;
        this.A09 = Collections.unmodifiableSet(set);
    }

    public C60X A00() {
        if (this.A09.contains("xappThreadSummary")) {
            return this.A08;
        }
        if (A0A == null) {
            synchronized (this) {
                if (A0A == null) {
                    A0A = C60V.A00;
                }
            }
        }
        return A0A;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C180208df) {
                C180208df c180208df = (C180208df) obj;
                if (!C24750yX.areEqual(this.A05, c180208df.A05) || this.A07 != c180208df.A07 || !C24750yX.areEqual(this.A00, c180208df.A00) || !C24750yX.areEqual(this.A03, c180208df.A03) || this.A06 != c180208df.A06 || !C24750yX.areEqual(this.A04, c180208df.A04) || !C24750yX.areEqual(this.A01, c180208df.A01) || !C24750yX.areEqual(this.A02, c180208df.A02) || !C24750yX.areEqual(A00(), c180208df.A00())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(A00(), (C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A04(this.A04, C2N6.A02(C2N6.A04(this.A03, C2N6.A04(this.A00, (C2N6.A03(this.A05) * 31) + AbstractC165647oU.A08(this.A07))) * 31, this.A06)))) * 31) - 1);
    }
}
