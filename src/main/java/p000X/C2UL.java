package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.channels.plugins.pause.pausedthreadmetadataprovider.PausedThreadMetaDataProviderImplementation;
import com.facebook.messaging.communitymessaging.plugins.bumpedthreads.threadsnippet.ThreadSnippetImplementation;
import com.facebook.messaging.marketplace.plugins.eyebrow.metadataprovider.MarketplaceThreadlistEyebrowMetadataProviderImplementation;
import com.facebook.messaging.marketplace.plugins.inboxtags.threadmetadataprovider.ThreadMetadataProviderImplementation;
import com.facebook.messaging.notify.plugins.mute.threadmetadataprovider.MuteThreadMetadataProviderImplementation;
import com.facebook.messaging.threadlist.plugins.core.threadmetadata.disappearingmessage.DisappearingMessageThreadMetadataProviderImplementation;
import com.facebook.messaging.threadlist.plugins.core.threadmetadata.pinned.PinnedThreadMetadataProviderImplementation;
import com.facebook.messaging.threadlist.plugins.core.threadmetadata.readreceipt.ReadReceiptThreadMetadataProviderImplementation;
import com.facebook.messaging.threadlist.plugins.core.threadmetadata.seenheads.SeenHeadsProviderImplementation;
import com.facebook.messaging.threadlist.plugins.core.threadmetadata.sendstate.SendStateProviderImplementation;
import com.facebook.messaging.threadlist.plugins.core.threadmetadata.textstyle.implementation.TextStyleProviderImplementation;
import com.facebook.messaging.threadlist.plugins.core.threadmetadata.timestamp.TimestampImplementation;
import com.facebook.messaging.threadlist.plugins.core.threadmetadata.unread.UnreadMessageImplementation;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.threadlist.threadmetadata.ThreadMetadataImplementation;
import com.facebook.systrace.Systrace;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.2UL, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2UL {
    public final C4KF A00;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public C2UL(final Context context, final FbUserSession fbUserSession, final EnumC35341fo enumC35341fo, String str) {
        C4KF c4kf;
        switch (str.hashCode()) {
            case -1709177359:
                if (str.equals("CategoryChannelsManagement")) {
                    c4kf = new C4KF(fbUserSession, context) { // from class: X.3P2
                        public final Context A01;
                        public final FbUserSession A02;
                        public final C4H2 A03 = C1Y9.A02;
                        public int A00 = -1;
                        public final C1YE A04 = C1YE.A01;

                        {
                            this.A01 = context;
                            this.A02 = fbUserSession;
                        }

                        @Override // p000X.C4KF
                        public ArrayList B0I() {
                            C18N.A19();
                            C1YE c1ye = this.A04;
                            c1ye.A05("messaging.threadlist.threadmetadataprovider.ThreadMetadataProviderInterfaceSpec", "getMetadataProvider");
                            try {
                                int i = this.A00;
                                int i2 = i;
                                if (i == -1) {
                                    i = 0;
                                    this.A00 = 0;
                                    i2 = 0;
                                }
                                ArrayList arrayListA0u = AnonymousClass001.A0u(i);
                                while (true) {
                                    int size = arrayListA0u.size();
                                    if (i2 == -1) {
                                        i2 = 0;
                                        this.A00 = 0;
                                    }
                                    if (size >= i2) {
                                        return arrayListA0u;
                                    }
                                    arrayListA0u.add(null);
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case -1499877767:
                if (str.equals("MarketplaceFolder")) {
                    c4kf = new C4KF(context, fbUserSession, enumC35341fo) { // from class: X.3P8
                        public MarketplaceThreadlistEyebrowMetadataProviderImplementation A01;
                        public ThreadMetadataProviderImplementation A02;
                        public MuteThreadMetadataProviderImplementation A03;
                        public SeenHeadsProviderImplementation A04;
                        public SendStateProviderImplementation A05;
                        public TimestampImplementation A06;
                        public Object A07;
                        public Object A08;
                        public Object A09;
                        public Object A0A;
                        public Object A0B;
                        public Object A0C;
                        public final Context A0D;
                        public final FbUserSession A0E;
                        public final EnumC35341fo A0H;
                        public final C4H2 A0F = C1Y9.A02;
                        public int A00 = -1;
                        public final C1YE A0G = C1YE.A01;

                        {
                            this.A0D = context;
                            this.A0E = fbUserSession;
                            this.A0H = enumC35341fo;
                        }

                        /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
                        private int A00() {
                            int i = this.A00;
                            int i2 = i;
                            if (i == -1) {
                                ?? A1N = AnonymousClass001.A1N(A02() ? 1 : 0);
                                int i3 = A1N;
                                if (A03()) {
                                    i3 = A1N + 1;
                                }
                                int i4 = i3;
                                if (A04()) {
                                    i4 = i3 + 1;
                                }
                                int i5 = i4;
                                if (A05()) {
                                    i5 = i4 + 1;
                                }
                                int i6 = i5;
                                if (A06()) {
                                    i6 = i5 + 1;
                                }
                                int i7 = i6;
                                if (A01()) {
                                    i7 = i6 + 1;
                                }
                                this.A00 = i7;
                                i2 = i7;
                            }
                            return i2;
                        }

                        private boolean A01() {
                            boolean zBooleanValue;
                            Boolean bool;
                            Object obj;
                            if (this.A07 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0G;
                                c1ye.A02("messaging.marketplace.eyebrow.metadataprovider.MarketplaceThreadlistEyebrowMetadataProviderImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0F.BZU("com.facebook.messaging.marketplace.plugins.eyebrow.MarketplaceEyebrowKillSwitch");
                                        if (boolBZU != null) {
                                            zBooleanValue = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            int i2 = C3AD.A00;
                                            if (i2 != i || (bool = C3AD.A01) == null) {
                                                if (C3AD.A01 == null || i2 != i) {
                                                    atomicIntegerA15.getAndIncrement();
                                                    c1ye.A03("messaging.marketplace.eyebrow.MarketplaceEyebrowKillSwitch");
                                                    try {
                                                        try {
                                                            C3AD.A01 = true;
                                                            C3AD.A00 = i;
                                                        } catch (Exception e) {
                                                            throw e;
                                                        }
                                                    } finally {
                                                        c1ye.A01();
                                                    }
                                                }
                                                zBooleanValue = C3AD.A01.booleanValue();
                                            } else {
                                                zBooleanValue = bool.booleanValue();
                                            }
                                        }
                                        if (zBooleanValue) {
                                            this.A01 = new MarketplaceThreadlistEyebrowMetadataProviderImplementation();
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A07 = obj;
                                    } catch (Exception e2) {
                                        this.A07 = C1Y5.A03;
                                        throw e2;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A07 != C1Y5.A03;
                        }

                        private boolean A02() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            if (this.A08 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0G;
                                c1ye.A02("messaging.marketplace.inboxtags.threadmetadataprovider.ThreadMetadataProviderImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0F.BZU("com.facebook.messaging.marketplace.plugins.inboxtags.MarketplaceInboxtagsKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (C2UQ.A00 != i || (bool = C2UQ.A01) == null) ? C2UQ.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            this.A02 = new ThreadMetadataProviderImplementation(this.A0D);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A08 = obj;
                                    } catch (Exception e) {
                                        this.A08 = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A08 != C1Y5.A03;
                        }

                        private boolean A03() {
                            Object obj;
                            if (this.A09 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0G;
                                c1ye.A02("messaging.notify.mute.threadmetadataprovider.MuteThreadMetadataProviderImplementation");
                                try {
                                    try {
                                        if (C18Q.A0i(this.A0F, c1ye, atomicIntegerA15)) {
                                            this.A03 = new MuteThreadMetadataProviderImplementation(this.A0D);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A09 = obj;
                                    } catch (Exception e) {
                                        this.A09 = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A09 != C1Y5.A03;
                        }

                        private boolean A04() {
                            Object obj;
                            if (this.A0A == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0G;
                                c1ye.A02("messaging.threadlist.core.threadmetadata.seenheads.SeenHeadsProviderImplementation");
                                try {
                                    try {
                                        if (C18Q.A0d(this.A0F, c1ye, "com.facebook.messaging.threadlist.plugins.core.ThreadlistCoreKillSwitch", atomicIntegerA15)) {
                                            this.A04 = new SeenHeadsProviderImplementation(this.A0E, this.A0D);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A0A = obj;
                                    } catch (Exception e) {
                                        this.A0A = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A0A != C1Y5.A03;
                        }

                        private boolean A05() {
                            Object obj;
                            if (this.A0B == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0G;
                                c1ye.A02("messaging.threadlist.core.threadmetadata.sendstate.SendStateProviderImplementation");
                                try {
                                    try {
                                        if (C18Q.A0d(this.A0F, c1ye, "com.facebook.messaging.threadlist.plugins.core.ThreadlistCoreKillSwitch", atomicIntegerA15)) {
                                            this.A05 = new SendStateProviderImplementation(this.A0E, this.A0D);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A0B = obj;
                                    } catch (Exception e) {
                                        this.A0B = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A0B != C1Y5.A03;
                        }

                        private boolean A06() {
                            Object obj;
                            if (this.A0C == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0G;
                                c1ye.A02("messaging.threadlist.core.threadmetadata.timestamp.TimestampImplementation");
                                try {
                                    try {
                                        if (C18Q.A0d(this.A0F, c1ye, "com.facebook.messaging.threadlist.plugins.core.ThreadlistCoreKillSwitch", atomicIntegerA15)) {
                                            this.A06 = new TimestampImplementation(this.A0D, this.A0E, this.A0H);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A0C = obj;
                                    } catch (Exception e) {
                                        this.A0C = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A0C != C1Y5.A03;
                        }

                        @Override // p000X.C4KF
                        public ArrayList B0I() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0G;
                            c1ye.A05("messaging.threadlist.threadmetadataprovider.ThreadMetadataProviderInterfaceSpec", "getMetadataProvider");
                            try {
                                ArrayList arrayListA0u = AnonymousClass001.A0u(A00());
                                try {
                                    if (A02()) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.marketplace.inboxtags.threadmetadataprovider.ThreadMetadataProviderImplementation", "getMetadataProvider");
                                        try {
                                            arrayListA0u.add((C52452Uk) C273418w.A0D(this.A02.A00));
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    }
                                    if (A03()) {
                                        C18O.A1F(c1ye, atomicIntegerA15);
                                        arrayListA0u.add(this.A03.A00());
                                        C18P.A18(c1ye);
                                    }
                                    if (A04()) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.threadlist.core.threadmetadata.seenheads.SeenHeadsProviderImplementation", "getMetadataProvider");
                                        arrayListA0u.add(this.A04.A00());
                                        C18P.A18(c1ye);
                                    }
                                    if (A05()) {
                                        C18O.A1C(c1ye, atomicIntegerA15);
                                        arrayListA0u.add(this.A05.A00());
                                        C18P.A18(c1ye);
                                    }
                                    if (A06()) {
                                        C18O.A1G(c1ye, atomicIntegerA15);
                                        arrayListA0u.add(this.A06.A00());
                                        C18P.A18(c1ye);
                                    }
                                    if (A01()) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.marketplace.eyebrow.metadataprovider.MarketplaceThreadlistEyebrowMetadataProviderImplementation", "getMetadataProvider");
                                        C3UX c3ux = (C3UX) this.A01.A00.getValue();
                                        C24750yX.A0K(c3ux, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadlist.thread.syncprotocol.metadataprovider.ThreadMetadataProvider<out com.facebook.xapp.messaging.threadlist.thread.row.model.api.ThreadMetadata>");
                                        arrayListA0u.add(c3ux);
                                    }
                                    while (arrayListA0u.size() < A00()) {
                                        arrayListA0u.add(null);
                                    }
                                    return arrayListA0u;
                                } finally {
                                    C18P.A18(c1ye);
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case -1284039920:
                if (str.equals("ArchivedFolder")) {
                    c4kf = new C4KF(context, fbUserSession, enumC35341fo) { // from class: X.3P4
                        public MuteThreadMetadataProviderImplementation A01;
                        public SeenHeadsProviderImplementation A02;
                        public SendStateProviderImplementation A03;
                        public TimestampImplementation A04;
                        public Object A05;
                        public Object A06;
                        public Object A07;
                        public Object A08;
                        public final Context A09;
                        public final FbUserSession A0A;
                        public final EnumC35341fo A0D;
                        public final C4H2 A0B = C1Y9.A02;
                        public int A00 = -1;
                        public final C1YE A0C = C1YE.A01;

                        {
                            this.A09 = context;
                            this.A0A = fbUserSession;
                            this.A0D = enumC35341fo;
                        }

                        /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
                        private int A00() {
                            int i = this.A00;
                            int i2 = i;
                            if (i == -1) {
                                ?? A1N = AnonymousClass001.A1N(A01() ? 1 : 0);
                                int i3 = A1N;
                                if (A02()) {
                                    i3 = A1N + 1;
                                }
                                int i4 = i3;
                                if (A03()) {
                                    i4 = i3 + 1;
                                }
                                int i5 = i4;
                                if (A04()) {
                                    i5 = i4 + 1;
                                }
                                this.A00 = i5;
                                i2 = i5;
                            }
                            return i2;
                        }

                        private boolean A01() {
                            Object obj;
                            if (this.A05 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0C;
                                c1ye.A02("messaging.notify.mute.threadmetadataprovider.MuteThreadMetadataProviderImplementation");
                                try {
                                    try {
                                        if (C18Q.A0i(this.A0B, c1ye, atomicIntegerA15)) {
                                            this.A01 = new MuteThreadMetadataProviderImplementation(this.A09);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A05 = obj;
                                    } catch (Exception e) {
                                        this.A05 = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A05 != C1Y5.A03;
                        }

                        private boolean A02() {
                            Object obj;
                            if (this.A06 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0C;
                                c1ye.A02("messaging.threadlist.core.threadmetadata.seenheads.SeenHeadsProviderImplementation");
                                try {
                                    try {
                                        if (C18Q.A0d(this.A0B, c1ye, "com.facebook.messaging.threadlist.plugins.core.ThreadlistCoreKillSwitch", atomicIntegerA15)) {
                                            this.A02 = new SeenHeadsProviderImplementation(this.A0A, this.A09);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A06 = obj;
                                    } catch (Exception e) {
                                        this.A06 = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A06 != C1Y5.A03;
                        }

                        private boolean A03() {
                            Object obj;
                            if (this.A07 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0C;
                                c1ye.A02("messaging.threadlist.core.threadmetadata.sendstate.SendStateProviderImplementation");
                                try {
                                    try {
                                        if (C18Q.A0d(this.A0B, c1ye, "com.facebook.messaging.threadlist.plugins.core.ThreadlistCoreKillSwitch", atomicIntegerA15)) {
                                            this.A03 = new SendStateProviderImplementation(this.A0A, this.A09);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A07 = obj;
                                    } catch (Exception e) {
                                        this.A07 = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A07 != C1Y5.A03;
                        }

                        private boolean A04() {
                            Object obj;
                            if (this.A08 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0C;
                                c1ye.A02("messaging.threadlist.core.threadmetadata.timestamp.TimestampImplementation");
                                try {
                                    try {
                                        if (C18Q.A0d(this.A0B, c1ye, "com.facebook.messaging.threadlist.plugins.core.ThreadlistCoreKillSwitch", atomicIntegerA15)) {
                                            this.A04 = new TimestampImplementation(this.A09, this.A0A, this.A0D);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A08 = obj;
                                    } catch (Exception e) {
                                        this.A08 = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A08 != C1Y5.A03;
                        }

                        @Override // p000X.C4KF
                        public ArrayList B0I() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0C;
                            c1ye.A05("messaging.threadlist.threadmetadataprovider.ThreadMetadataProviderInterfaceSpec", "getMetadataProvider");
                            try {
                                ArrayList arrayListA0u = AnonymousClass001.A0u(A00());
                                if (A01()) {
                                    C18O.A1F(c1ye, atomicIntegerA15);
                                    try {
                                        try {
                                            arrayListA0u.add(this.A01.A00());
                                            C18P.A18(c1ye);
                                        } finally {
                                            C18P.A18(c1ye);
                                        }
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                }
                                if (A02()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.threadlist.core.threadmetadata.seenheads.SeenHeadsProviderImplementation", "getMetadataProvider");
                                    arrayListA0u.add(this.A02.A00());
                                    C18P.A18(c1ye);
                                }
                                if (A03()) {
                                    C18O.A1C(c1ye, atomicIntegerA15);
                                    arrayListA0u.add(this.A03.A00());
                                    C18P.A18(c1ye);
                                }
                                if (A04()) {
                                    C18O.A1G(c1ye, atomicIntegerA15);
                                    arrayListA0u.add(this.A04.A00());
                                }
                                while (arrayListA0u.size() < A00()) {
                                    arrayListA0u.add(null);
                                }
                                return arrayListA0u;
                            } finally {
                                c1ye.A00();
                            }
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case -590969653:
                if (str.equals("MessageRequests")) {
                    c4kf = new C4KF(context, fbUserSession, enumC35341fo) { // from class: X.2yN
                        public MuteThreadMetadataProviderImplementation A01;
                        public SendStateProviderImplementation A02;
                        public TimestampImplementation A03;
                        public ThreadMetadataImplementation A04;
                        public Object A05;
                        public Object A06;
                        public Object A07;
                        public Object A08;
                        public final Context A09;
                        public final FbUserSession A0A;
                        public final EnumC35341fo A0D;
                        public final C4H2 A0B = C1Y9.A02;
                        public int A00 = -1;
                        public final C1YE A0C = C1YE.A01;

                        {
                            this.A09 = context;
                            this.A0A = fbUserSession;
                            this.A0D = enumC35341fo;
                        }

                        /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
                        private int A00() {
                            int i = this.A00;
                            int i2 = i;
                            if (i == -1) {
                                ?? A1N = AnonymousClass001.A1N(A04() ? 1 : 0);
                                int i3 = A1N;
                                if (A01()) {
                                    i3 = A1N + 1;
                                }
                                int i4 = i3;
                                if (A02()) {
                                    i4 = i3 + 1;
                                }
                                int i5 = i4;
                                if (A03()) {
                                    i5 = i4 + 1;
                                }
                                this.A00 = i5;
                                i2 = i5;
                            }
                            return i2;
                        }

                        private boolean A01() {
                            Object obj;
                            if (this.A05 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0C;
                                c1ye.A02("messaging.notify.mute.threadmetadataprovider.MuteThreadMetadataProviderImplementation");
                                try {
                                    try {
                                        if (C18Q.A0i(this.A0B, c1ye, atomicIntegerA15)) {
                                            this.A01 = new MuteThreadMetadataProviderImplementation(this.A09);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A05 = obj;
                                    } catch (Exception e) {
                                        this.A05 = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A05 != C1Y5.A03;
                        }

                        private boolean A02() {
                            Object obj;
                            if (this.A06 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0C;
                                c1ye.A02("messaging.threadlist.core.threadmetadata.sendstate.SendStateProviderImplementation");
                                try {
                                    try {
                                        if (C18Q.A0d(this.A0B, c1ye, "com.facebook.messaging.threadlist.plugins.core.ThreadlistCoreKillSwitch", atomicIntegerA15)) {
                                            this.A02 = new SendStateProviderImplementation(this.A0A, this.A09);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A06 = obj;
                                    } catch (Exception e) {
                                        this.A06 = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A06 != C1Y5.A03;
                        }

                        private boolean A03() {
                            Object obj;
                            if (this.A07 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0C;
                                c1ye.A02("messaging.threadlist.core.threadmetadata.timestamp.TimestampImplementation");
                                try {
                                    try {
                                        if (C18Q.A0d(this.A0B, c1ye, "com.facebook.messaging.threadlist.plugins.core.ThreadlistCoreKillSwitch", atomicIntegerA15)) {
                                            this.A03 = new TimestampImplementation(this.A09, this.A0A, this.A0D);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A07 = obj;
                                    } catch (Exception e) {
                                        this.A07 = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A07 != C1Y5.A03;
                        }

                        private boolean A04() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            if (this.A08 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0C;
                                c1ye.A02("messaging.wellbeing.unknowncontact.messagerequests.threadlist.threadmetadata.ThreadMetadataImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0B.BZU("com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.threadlist.WellbeingUnknowncontactMessagerequestsThreadlistKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (C2Ue.A00 != i || (bool = C2Ue.A01) == null) ? C2Ue.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            this.A04 = new ThreadMetadataImplementation(this.A0A);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A08 = obj;
                                    } catch (Exception e) {
                                        this.A08 = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A08 != C1Y5.A03;
                        }

                        @Override // p000X.C4KF
                        public ArrayList B0I() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0C;
                            c1ye.A05("messaging.threadlist.threadmetadataprovider.ThreadMetadataProviderInterfaceSpec", "getMetadataProvider");
                            try {
                                ArrayList arrayListA0u = AnonymousClass001.A0u(A00());
                                try {
                                    if (A04()) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.wellbeing.unknowncontact.messagerequests.threadlist.threadmetadata.ThreadMetadataImplementation", "getMetadataProvider");
                                        try {
                                            arrayListA0u.add((C2V4) this.A04.A01.getValue());
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    }
                                    if (A01()) {
                                        C18O.A1F(c1ye, atomicIntegerA15);
                                        arrayListA0u.add(this.A01.A00());
                                        C18P.A18(c1ye);
                                    }
                                    if (A02()) {
                                        C18O.A1C(c1ye, atomicIntegerA15);
                                        arrayListA0u.add(this.A02.A00());
                                        C18P.A18(c1ye);
                                    }
                                    if (A03()) {
                                        C18O.A1G(c1ye, atomicIntegerA15);
                                        arrayListA0u.add(this.A03.A00());
                                    }
                                    while (arrayListA0u.size() < A00()) {
                                        arrayListA0u.add(null);
                                    }
                                    return arrayListA0u;
                                } finally {
                                    C18P.A18(c1ye);
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case -572235157:
                if (str.equals("InteropFolder")) {
                    c4kf = new C4KF(context, fbUserSession, enumC35341fo) { // from class: X.3P6
                        public MuteThreadMetadataProviderImplementation A01;
                        public SeenHeadsProviderImplementation A02;
                        public SendStateProviderImplementation A03;
                        public TimestampImplementation A04;
                        public UnreadMessageImplementation A05;
                        public Object A06;
                        public Object A07;
                        public Object A08;
                        public Object A09;
                        public Object A0A;
                        public final Context A0B;
                        public final FbUserSession A0C;
                        public final EnumC35341fo A0F;
                        public final C4H2 A0D = C1Y9.A02;
                        public int A00 = -1;
                        public final C1YE A0E = C1YE.A01;

                        {
                            this.A0B = context;
                            this.A0C = fbUserSession;
                            this.A0F = enumC35341fo;
                        }

                        /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
                        private int A00() {
                            int i = this.A00;
                            int i2 = i;
                            if (i == -1) {
                                ?? A1N = AnonymousClass001.A1N(A01() ? 1 : 0);
                                int i3 = A1N;
                                if (A02()) {
                                    i3 = A1N + 1;
                                }
                                int i4 = i3;
                                if (A03()) {
                                    i4 = i3 + 1;
                                }
                                int i5 = i4;
                                if (A04()) {
                                    i5 = i4 + 1;
                                }
                                int i6 = i5;
                                if (A05()) {
                                    i6 = i5 + 1;
                                }
                                this.A00 = i6;
                                i2 = i6;
                            }
                            return i2;
                        }

                        private boolean A01() {
                            Object obj;
                            if (this.A06 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0E;
                                c1ye.A02("messaging.notify.mute.threadmetadataprovider.MuteThreadMetadataProviderImplementation");
                                try {
                                    try {
                                        if (C18Q.A0i(this.A0D, c1ye, atomicIntegerA15)) {
                                            this.A01 = new MuteThreadMetadataProviderImplementation(this.A0B);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A06 = obj;
                                    } catch (Exception e) {
                                        this.A06 = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A06 != C1Y5.A03;
                        }

                        private boolean A02() {
                            Object obj;
                            if (this.A07 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0E;
                                c1ye.A02("messaging.threadlist.core.threadmetadata.seenheads.SeenHeadsProviderImplementation");
                                try {
                                    try {
                                        if (C18Q.A0d(this.A0D, c1ye, "com.facebook.messaging.threadlist.plugins.core.ThreadlistCoreKillSwitch", atomicIntegerA15)) {
                                            this.A02 = new SeenHeadsProviderImplementation(this.A0C, this.A0B);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A07 = obj;
                                    } catch (Exception e) {
                                        this.A07 = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A07 != C1Y5.A03;
                        }

                        private boolean A03() {
                            Object obj;
                            if (this.A08 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0E;
                                c1ye.A02("messaging.threadlist.core.threadmetadata.sendstate.SendStateProviderImplementation");
                                try {
                                    try {
                                        if (C18Q.A0d(this.A0D, c1ye, "com.facebook.messaging.threadlist.plugins.core.ThreadlistCoreKillSwitch", atomicIntegerA15)) {
                                            this.A03 = new SendStateProviderImplementation(this.A0C, this.A0B);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A08 = obj;
                                    } catch (Exception e) {
                                        this.A08 = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A08 != C1Y5.A03;
                        }

                        private boolean A04() {
                            Object obj;
                            if (this.A09 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0E;
                                c1ye.A02("messaging.threadlist.core.threadmetadata.timestamp.TimestampImplementation");
                                try {
                                    try {
                                        if (C18Q.A0d(this.A0D, c1ye, "com.facebook.messaging.threadlist.plugins.core.ThreadlistCoreKillSwitch", atomicIntegerA15)) {
                                            this.A04 = new TimestampImplementation(this.A0B, this.A0C, this.A0F);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A09 = obj;
                                    } catch (Exception e) {
                                        this.A09 = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A09 != C1Y5.A03;
                        }

                        private boolean A05() {
                            Object obj;
                            if (this.A0A == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0E;
                                c1ye.A02("messaging.threadlist.core.threadmetadata.unread.UnreadMessageImplementation");
                                try {
                                    try {
                                        if (C18Q.A0d(this.A0D, c1ye, "com.facebook.messaging.threadlist.plugins.core.ThreadlistCoreKillSwitch", atomicIntegerA15)) {
                                            this.A05 = new UnreadMessageImplementation();
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A0A = obj;
                                    } catch (Exception e) {
                                        this.A0A = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A0A != C1Y5.A03;
                        }

                        @Override // p000X.C4KF
                        public ArrayList B0I() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0E;
                            c1ye.A05("messaging.threadlist.threadmetadataprovider.ThreadMetadataProviderInterfaceSpec", "getMetadataProvider");
                            try {
                                ArrayList arrayListA0u = AnonymousClass001.A0u(A00());
                                try {
                                    if (A01()) {
                                        C18O.A1F(c1ye, atomicIntegerA15);
                                        try {
                                            arrayListA0u.add(this.A01.A00());
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    }
                                    if (A02()) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.threadlist.core.threadmetadata.seenheads.SeenHeadsProviderImplementation", "getMetadataProvider");
                                        arrayListA0u.add(this.A02.A00());
                                        C18P.A18(c1ye);
                                    }
                                    if (A03()) {
                                        C18O.A1C(c1ye, atomicIntegerA15);
                                        arrayListA0u.add(this.A03.A00());
                                        C18P.A18(c1ye);
                                    }
                                    if (A04()) {
                                        C18O.A1G(c1ye, atomicIntegerA15);
                                        arrayListA0u.add(this.A04.A00());
                                        C18P.A18(c1ye);
                                    }
                                    if (A05()) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.threadlist.core.threadmetadata.unread.UnreadMessageImplementation", "getMetadataProvider");
                                        C2V6 c2v6 = (C2V6) this.A05.A00.A00.get();
                                        if (c2v6 == null) {
                                            C24750yX.A0K(c2v6, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadlist.thread.syncprotocol.metadataprovider.ThreadMetadataProvider<out com.facebook.xapp.messaging.threadlist.thread.row.model.api.ThreadMetadata>");
                                            throw C0RU.createAndThrow();
                                        }
                                        arrayListA0u.add(c2v6);
                                    }
                                    while (arrayListA0u.size() < A00()) {
                                        arrayListA0u.add(null);
                                    }
                                    return arrayListA0u;
                                } finally {
                                    C18P.A18(c1ye);
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case -555589379:
                if (str.equals("SupportFolder")) {
                    c4kf = new C4KF(context, fbUserSession, enumC35341fo) { // from class: X.3P5
                        public MuteThreadMetadataProviderImplementation A01;
                        public SeenHeadsProviderImplementation A02;
                        public SendStateProviderImplementation A03;
                        public TimestampImplementation A04;
                        public Object A05;
                        public Object A06;
                        public Object A07;
                        public Object A08;
                        public final Context A09;
                        public final FbUserSession A0A;
                        public final EnumC35341fo A0D;
                        public final C4H2 A0B = C1Y9.A02;
                        public int A00 = -1;
                        public final C1YE A0C = C1YE.A01;

                        {
                            this.A09 = context;
                            this.A0A = fbUserSession;
                            this.A0D = enumC35341fo;
                        }

                        /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
                        private int A00() {
                            int i = this.A00;
                            int i2 = i;
                            if (i == -1) {
                                ?? A1N = AnonymousClass001.A1N(A01() ? 1 : 0);
                                int i3 = A1N;
                                if (A02()) {
                                    i3 = A1N + 1;
                                }
                                int i4 = i3;
                                if (A03()) {
                                    i4 = i3 + 1;
                                }
                                int i5 = i4;
                                if (A04()) {
                                    i5 = i4 + 1;
                                }
                                this.A00 = i5;
                                i2 = i5;
                            }
                            return i2;
                        }

                        private boolean A01() {
                            Object obj;
                            if (this.A05 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0C;
                                c1ye.A02("messaging.notify.mute.threadmetadataprovider.MuteThreadMetadataProviderImplementation");
                                try {
                                    try {
                                        if (C18Q.A0i(this.A0B, c1ye, atomicIntegerA15)) {
                                            this.A01 = new MuteThreadMetadataProviderImplementation(this.A09);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A05 = obj;
                                    } catch (Exception e) {
                                        this.A05 = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A05 != C1Y5.A03;
                        }

                        private boolean A02() {
                            Object obj;
                            if (this.A06 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0C;
                                c1ye.A02("messaging.threadlist.core.threadmetadata.seenheads.SeenHeadsProviderImplementation");
                                try {
                                    try {
                                        if (C18Q.A0d(this.A0B, c1ye, "com.facebook.messaging.threadlist.plugins.core.ThreadlistCoreKillSwitch", atomicIntegerA15)) {
                                            this.A02 = new SeenHeadsProviderImplementation(this.A0A, this.A09);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A06 = obj;
                                    } catch (Exception e) {
                                        this.A06 = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A06 != C1Y5.A03;
                        }

                        private boolean A03() {
                            Object obj;
                            if (this.A07 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0C;
                                c1ye.A02("messaging.threadlist.core.threadmetadata.sendstate.SendStateProviderImplementation");
                                try {
                                    try {
                                        if (C18Q.A0d(this.A0B, c1ye, "com.facebook.messaging.threadlist.plugins.core.ThreadlistCoreKillSwitch", atomicIntegerA15)) {
                                            this.A03 = new SendStateProviderImplementation(this.A0A, this.A09);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A07 = obj;
                                    } catch (Exception e) {
                                        this.A07 = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A07 != C1Y5.A03;
                        }

                        private boolean A04() {
                            Object obj;
                            if (this.A08 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0C;
                                c1ye.A02("messaging.threadlist.core.threadmetadata.timestamp.TimestampImplementation");
                                try {
                                    try {
                                        if (C18Q.A0d(this.A0B, c1ye, "com.facebook.messaging.threadlist.plugins.core.ThreadlistCoreKillSwitch", atomicIntegerA15)) {
                                            this.A04 = new TimestampImplementation(this.A09, this.A0A, this.A0D);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A08 = obj;
                                    } catch (Exception e) {
                                        this.A08 = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A08 != C1Y5.A03;
                        }

                        @Override // p000X.C4KF
                        public ArrayList B0I() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0C;
                            c1ye.A05("messaging.threadlist.threadmetadataprovider.ThreadMetadataProviderInterfaceSpec", "getMetadataProvider");
                            try {
                                ArrayList arrayListA0u = AnonymousClass001.A0u(A00());
                                if (A01()) {
                                    C18O.A1F(c1ye, atomicIntegerA15);
                                    try {
                                        try {
                                            arrayListA0u.add(this.A01.A00());
                                            C18P.A18(c1ye);
                                        } finally {
                                            C18P.A18(c1ye);
                                        }
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                }
                                if (A02()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.threadlist.core.threadmetadata.seenheads.SeenHeadsProviderImplementation", "getMetadataProvider");
                                    arrayListA0u.add(this.A02.A00());
                                    C18P.A18(c1ye);
                                }
                                if (A03()) {
                                    C18O.A1C(c1ye, atomicIntegerA15);
                                    arrayListA0u.add(this.A03.A00());
                                    C18P.A18(c1ye);
                                }
                                if (A04()) {
                                    C18O.A1G(c1ye, atomicIntegerA15);
                                    arrayListA0u.add(this.A04.A00());
                                }
                                while (arrayListA0u.size() < A00()) {
                                    arrayListA0u.add(null);
                                }
                                return arrayListA0u;
                            } finally {
                                c1ye.A00();
                            }
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case 70791782:
                if (str.equals("Inbox")) {
                    c4kf = new C4KF(context, fbUserSession, enumC35341fo) { // from class: X.2UM
                        public PausedThreadMetaDataProviderImplementation A01;
                        public ThreadSnippetImplementation A02;
                        public ThreadMetadataProviderImplementation A03;
                        public com.facebook.messaging.newfriendbump.plugins.threaditem.threadmetadataprovider.ThreadMetadataProviderImplementation A04;
                        public MuteThreadMetadataProviderImplementation A05;
                        public DisappearingMessageThreadMetadataProviderImplementation A06;
                        public PinnedThreadMetadataProviderImplementation A07;
                        public ReadReceiptThreadMetadataProviderImplementation A08;
                        public SeenHeadsProviderImplementation A09;
                        public SendStateProviderImplementation A0A;
                        public TimestampImplementation A0B;
                        public UnreadMessageImplementation A0C;
                        public ThreadMetadataImplementation A0D;
                        public Object A0E;
                        public Object A0F;
                        public Object A0G;
                        public Object A0H;
                        public Object A0I;
                        public Object A0J;
                        public Object A0K;
                        public Object A0L;
                        public Object A0M;
                        public Object A0N;
                        public Object A0O;
                        public Object A0P;
                        public Object A0Q;
                        public final Context A0R;
                        public final FbUserSession A0S;
                        public final EnumC35341fo A0V;
                        public final C4H2 A0T = C1Y9.A02;
                        public int A00 = -1;
                        public final C1YE A0U = C1YE.A01;

                        {
                            this.A0R = context;
                            this.A0S = fbUserSession;
                            this.A0V = enumC35341fo;
                        }

                        private int A00() {
                            int i = this.A00;
                            if (i == -1) {
                                i = A04() ? 1 : 0;
                                if (A03()) {
                                    i++;
                                }
                                if (A05()) {
                                    i++;
                                }
                                if (A07()) {
                                    i++;
                                }
                                if (A09()) {
                                    i++;
                                }
                                if (A0A()) {
                                    i++;
                                }
                                if (A0B()) {
                                    i++;
                                }
                                if (A02()) {
                                    i++;
                                }
                                if (A01()) {
                                    i++;
                                }
                                if (A06()) {
                                    i++;
                                }
                                if (A08()) {
                                    i++;
                                }
                                if (A0D()) {
                                    i++;
                                }
                                if (A0C()) {
                                    i++;
                                }
                                this.A00 = i;
                            }
                            return i;
                        }

                        private boolean A01() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            if (this.A0E == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0U;
                                c1ye.A02("messaging.channels.pause.pausedthreadmetadataprovider.PausedThreadMetaDataProviderImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0T.BZU("com.facebook.messaging.channels.plugins.pause.ChannelsPauseKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (C2Ua.A00 != i || (bool = C2Ua.A01) == null) ? C2Ua.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            this.A01 = new PausedThreadMetaDataProviderImplementation(this.A0R);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A0E = obj;
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, -1763805368);
                                        }
                                    } catch (Exception e) {
                                        this.A0E = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0E != C1Y5.A03;
                        }

                        private boolean A02() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            if (this.A0F == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0U;
                                c1ye.A02("messaging.communitymessaging.bumpedthreads.threadsnippet.ThreadSnippetImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0T.BZU("com.facebook.messaging.communitymessaging.plugins.bumpedthreads.CommunitymessagingBumpedthreadsKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (C2UY.A00 != i || (bool = C2UY.A01) == null) ? C2UY.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            this.A02 = new ThreadSnippetImplementation();
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A0F = obj;
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, -1763805368);
                                        }
                                    } catch (Exception e) {
                                        this.A0F = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0F != C1Y5.A03;
                        }

                        private boolean A03() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            if (this.A0G == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0U;
                                c1ye.A02("messaging.marketplace.inboxtags.threadmetadataprovider.ThreadMetadataProviderImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0T.BZU("com.facebook.messaging.marketplace.plugins.inboxtags.MarketplaceInboxtagsKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (C2UQ.A00 != i || (bool = C2UQ.A01) == null) ? C2UQ.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            this.A03 = new ThreadMetadataProviderImplementation(this.A0R);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A0G = obj;
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, -1763805368);
                                        }
                                    } catch (Exception e) {
                                        this.A0G = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0G != C1Y5.A03;
                        }

                        private boolean A04() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            if (this.A0H == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0U;
                                c1ye.A02("messaging.newfriendbump.threaditem.threadmetadataprovider.ThreadMetadataProviderImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0T.BZU("com.facebook.messaging.newfriendbump.plugins.threaditem.NewfriendbumpThreaditemKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (C2PM.A00 != i || (bool = C2PM.A01) == null) ? C2PM.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            this.A04 = new com.facebook.messaging.newfriendbump.plugins.threaditem.threadmetadataprovider.ThreadMetadataProviderImplementation(this.A0R);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A0H = obj;
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, -1763805368);
                                        }
                                    } catch (Exception e) {
                                        this.A0H = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0H != C1Y5.A03;
                        }

                        private boolean A05() {
                            boolean zBooleanValue;
                            Object obj;
                            if (this.A0I == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0U;
                                c1ye.A02("messaging.notify.mute.threadmetadataprovider.MuteThreadMetadataProviderImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0T.BZU("com.facebook.messaging.notify.plugins.mute.NotifyMuteKillSwitch");
                                        if (boolBZU != null) {
                                            zBooleanValue = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            Boolean boolA00 = C2US.A00(i);
                                            zBooleanValue = boolA00 != null ? boolA00.booleanValue() : C2US.A01(c1ye, atomicInteger, i);
                                        }
                                        if (zBooleanValue) {
                                            this.A05 = new MuteThreadMetadataProviderImplementation(this.A0R);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A0I = obj;
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, -1763805368);
                                        }
                                    } catch (Exception e) {
                                        this.A0I = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0I != C1Y5.A03;
                        }

                        private boolean A06() {
                            boolean zBooleanValue;
                            Object obj;
                            if (this.A0J == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0U;
                                c1ye.A02("messaging.threadlist.core.threadmetadata.disappearingmessage.DisappearingMessageThreadMetadataProviderImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0T.BZU("com.facebook.messaging.threadlist.plugins.core.ThreadlistCoreKillSwitch");
                                        if (boolBZU != null) {
                                            zBooleanValue = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            Boolean boolA00 = AbstractC37031io.A00(i);
                                            zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC37031io.A01(c1ye, atomicInteger, i);
                                        }
                                        if (zBooleanValue) {
                                            this.A06 = new DisappearingMessageThreadMetadataProviderImplementation();
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A0J = obj;
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, -1763805368);
                                        }
                                    } catch (Exception e) {
                                        this.A0J = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0J != C1Y5.A03;
                        }

                        private boolean A07() {
                            boolean zBooleanValue;
                            Object obj;
                            if (this.A0K == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0U;
                                c1ye.A02("messaging.threadlist.core.threadmetadata.pinned.PinnedThreadMetadataProviderImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0T.BZU("com.facebook.messaging.threadlist.plugins.core.ThreadlistCoreKillSwitch");
                                        if (boolBZU != null) {
                                            zBooleanValue = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            Boolean boolA00 = AbstractC37031io.A00(i);
                                            zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC37031io.A01(c1ye, atomicInteger, i);
                                        }
                                        if (zBooleanValue) {
                                            this.A07 = new PinnedThreadMetadataProviderImplementation(this.A0R);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A0K = obj;
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, -1763805368);
                                        }
                                    } catch (Exception e) {
                                        this.A0K = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0K != C1Y5.A03;
                        }

                        private boolean A08() {
                            boolean zBooleanValue;
                            Object obj;
                            if (this.A0L == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0U;
                                c1ye.A02("messaging.threadlist.core.threadmetadata.readreceipt.ReadReceiptThreadMetadataProviderImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0T.BZU("com.facebook.messaging.threadlist.plugins.core.ThreadlistCoreKillSwitch");
                                        if (boolBZU != null) {
                                            zBooleanValue = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            Boolean boolA00 = AbstractC37031io.A00(i);
                                            zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC37031io.A01(c1ye, atomicInteger, i);
                                        }
                                        if (zBooleanValue) {
                                            this.A08 = new ReadReceiptThreadMetadataProviderImplementation();
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A0L = obj;
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, -1763805368);
                                        }
                                    } catch (Exception e) {
                                        this.A0L = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0L != C1Y5.A03;
                        }

                        private boolean A09() {
                            boolean zBooleanValue;
                            Object obj;
                            if (this.A0M == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0U;
                                c1ye.A02("messaging.threadlist.core.threadmetadata.seenheads.SeenHeadsProviderImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0T.BZU("com.facebook.messaging.threadlist.plugins.core.ThreadlistCoreKillSwitch");
                                        if (boolBZU != null) {
                                            zBooleanValue = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            Boolean boolA00 = AbstractC37031io.A00(i);
                                            zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC37031io.A01(c1ye, atomicInteger, i);
                                        }
                                        if (zBooleanValue) {
                                            this.A09 = new SeenHeadsProviderImplementation(this.A0S, this.A0R);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A0M = obj;
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, -1763805368);
                                        }
                                    } catch (Exception e) {
                                        this.A0M = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0M != C1Y5.A03;
                        }

                        private boolean A0A() {
                            boolean zBooleanValue;
                            Object obj;
                            if (this.A0N == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0U;
                                c1ye.A02("messaging.threadlist.core.threadmetadata.sendstate.SendStateProviderImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0T.BZU("com.facebook.messaging.threadlist.plugins.core.ThreadlistCoreKillSwitch");
                                        if (boolBZU != null) {
                                            zBooleanValue = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            Boolean boolA00 = AbstractC37031io.A00(i);
                                            zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC37031io.A01(c1ye, atomicInteger, i);
                                        }
                                        if (zBooleanValue) {
                                            this.A0A = new SendStateProviderImplementation(this.A0S, this.A0R);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A0N = obj;
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, -1763805368);
                                        }
                                    } catch (Exception e) {
                                        this.A0N = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0N != C1Y5.A03;
                        }

                        private boolean A0B() {
                            boolean zBooleanValue;
                            Object obj;
                            if (this.A0O == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0U;
                                c1ye.A02("messaging.threadlist.core.threadmetadata.timestamp.TimestampImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0T.BZU("com.facebook.messaging.threadlist.plugins.core.ThreadlistCoreKillSwitch");
                                        if (boolBZU != null) {
                                            zBooleanValue = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            Boolean boolA00 = AbstractC37031io.A00(i);
                                            zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC37031io.A01(c1ye, atomicInteger, i);
                                        }
                                        if (zBooleanValue) {
                                            this.A0B = new TimestampImplementation(this.A0R, this.A0S, this.A0V);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A0O = obj;
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, -1763805368);
                                        }
                                    } catch (Exception e) {
                                        this.A0O = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0O != C1Y5.A03;
                        }

                        private boolean A0C() {
                            boolean zBooleanValue;
                            Object obj;
                            if (this.A0P == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0U;
                                c1ye.A02("messaging.threadlist.core.threadmetadata.unread.UnreadMessageImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0T.BZU("com.facebook.messaging.threadlist.plugins.core.ThreadlistCoreKillSwitch");
                                        if (boolBZU != null) {
                                            zBooleanValue = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            Boolean boolA00 = AbstractC37031io.A00(i);
                                            zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC37031io.A01(c1ye, atomicInteger, i);
                                        }
                                        if (zBooleanValue) {
                                            this.A0C = new UnreadMessageImplementation();
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A0P = obj;
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, -1763805368);
                                        }
                                    } catch (Exception e) {
                                        this.A0P = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0P != C1Y5.A03;
                        }

                        private boolean A0D() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            if (this.A0Q == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0U;
                                c1ye.A02("messaging.wellbeing.unknowncontact.messagerequests.threadlist.threadmetadata.ThreadMetadataImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0T.BZU("com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.threadlist.WellbeingUnknowncontactMessagerequestsThreadlistKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (C2Ue.A00 != i || (bool = C2Ue.A01) == null) ? C2Ue.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            this.A0D = new ThreadMetadataImplementation(this.A0S);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A0Q = obj;
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, -1763805368);
                                        }
                                    } catch (Exception e) {
                                        this.A0Q = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0Q != C1Y5.A03;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:115:0x025f A[Catch: all -> 0x0267, LOOP:0: B:113:0x0255->B:115:0x025f, LOOP_END, TRY_LEAVE, TryCatch #2 {all -> 0x0267, blocks: (B:3:0x000f, B:5:0x001e, B:7:0x0035, B:9:0x003d, B:108:0x0243, B:109:0x0246, B:10:0x0043, B:12:0x0049, B:14:0x0060, B:16:0x0068, B:17:0x006e, B:19:0x0074, B:21:0x0085, B:23:0x008d, B:24:0x0093, B:26:0x0099, B:30:0x00b4, B:32:0x00bc, B:33:0x00c2, B:35:0x00c8, B:37:0x00d9, B:39:0x00e1, B:40:0x00e7, B:42:0x00ed, B:44:0x00fe, B:46:0x0106, B:47:0x010c, B:49:0x0112, B:51:0x0123, B:53:0x012b, B:54:0x0131, B:56:0x0137, B:60:0x0152, B:62:0x015a, B:63:0x0160, B:65:0x0166, B:69:0x0181, B:71:0x0189, B:72:0x018f, B:74:0x0195, B:78:0x01b0, B:80:0x01b8, B:81:0x01be, B:83:0x01c4, B:87:0x01df, B:89:0x01e7, B:90:0x01ed, B:92:0x01f3, B:94:0x0208, B:96:0x0210, B:97:0x0216, B:99:0x021c, B:110:0x0247, B:112:0x024f, B:113:0x0255, B:115:0x025f, B:6:0x0026, B:106:0x0241, B:13:0x0051, B:20:0x007c, B:27:0x00a1, B:29:0x00b1, B:103:0x0238, B:104:0x023f, B:36:0x00d0, B:43:0x00f5, B:50:0x011a, B:57:0x013f, B:59:0x014f, B:66:0x016e, B:68:0x017e, B:75:0x019d, B:77:0x01ad, B:84:0x01cc, B:86:0x01dc, B:93:0x01fb, B:100:0x0224, B:102:0x0234), top: B:123:0x000f, inners: #1 }] */
                        /* JADX WARN: Removed duplicated region for block: B:35:0x00c8 A[Catch: all -> 0x0267, TRY_LEAVE, TryCatch #2 {all -> 0x0267, blocks: (B:3:0x000f, B:5:0x001e, B:7:0x0035, B:9:0x003d, B:108:0x0243, B:109:0x0246, B:10:0x0043, B:12:0x0049, B:14:0x0060, B:16:0x0068, B:17:0x006e, B:19:0x0074, B:21:0x0085, B:23:0x008d, B:24:0x0093, B:26:0x0099, B:30:0x00b4, B:32:0x00bc, B:33:0x00c2, B:35:0x00c8, B:37:0x00d9, B:39:0x00e1, B:40:0x00e7, B:42:0x00ed, B:44:0x00fe, B:46:0x0106, B:47:0x010c, B:49:0x0112, B:51:0x0123, B:53:0x012b, B:54:0x0131, B:56:0x0137, B:60:0x0152, B:62:0x015a, B:63:0x0160, B:65:0x0166, B:69:0x0181, B:71:0x0189, B:72:0x018f, B:74:0x0195, B:78:0x01b0, B:80:0x01b8, B:81:0x01be, B:83:0x01c4, B:87:0x01df, B:89:0x01e7, B:90:0x01ed, B:92:0x01f3, B:94:0x0208, B:96:0x0210, B:97:0x0216, B:99:0x021c, B:110:0x0247, B:112:0x024f, B:113:0x0255, B:115:0x025f, B:6:0x0026, B:106:0x0241, B:13:0x0051, B:20:0x007c, B:27:0x00a1, B:29:0x00b1, B:103:0x0238, B:104:0x023f, B:36:0x00d0, B:43:0x00f5, B:50:0x011a, B:57:0x013f, B:59:0x014f, B:66:0x016e, B:68:0x017e, B:75:0x019d, B:77:0x01ad, B:84:0x01cc, B:86:0x01dc, B:93:0x01fb, B:100:0x0224, B:102:0x0234), top: B:123:0x000f, inners: #1 }] */
                        /* JADX WARN: Removed duplicated region for block: B:42:0x00ed A[Catch: all -> 0x0267, TRY_LEAVE, TryCatch #2 {all -> 0x0267, blocks: (B:3:0x000f, B:5:0x001e, B:7:0x0035, B:9:0x003d, B:108:0x0243, B:109:0x0246, B:10:0x0043, B:12:0x0049, B:14:0x0060, B:16:0x0068, B:17:0x006e, B:19:0x0074, B:21:0x0085, B:23:0x008d, B:24:0x0093, B:26:0x0099, B:30:0x00b4, B:32:0x00bc, B:33:0x00c2, B:35:0x00c8, B:37:0x00d9, B:39:0x00e1, B:40:0x00e7, B:42:0x00ed, B:44:0x00fe, B:46:0x0106, B:47:0x010c, B:49:0x0112, B:51:0x0123, B:53:0x012b, B:54:0x0131, B:56:0x0137, B:60:0x0152, B:62:0x015a, B:63:0x0160, B:65:0x0166, B:69:0x0181, B:71:0x0189, B:72:0x018f, B:74:0x0195, B:78:0x01b0, B:80:0x01b8, B:81:0x01be, B:83:0x01c4, B:87:0x01df, B:89:0x01e7, B:90:0x01ed, B:92:0x01f3, B:94:0x0208, B:96:0x0210, B:97:0x0216, B:99:0x021c, B:110:0x0247, B:112:0x024f, B:113:0x0255, B:115:0x025f, B:6:0x0026, B:106:0x0241, B:13:0x0051, B:20:0x007c, B:27:0x00a1, B:29:0x00b1, B:103:0x0238, B:104:0x023f, B:36:0x00d0, B:43:0x00f5, B:50:0x011a, B:57:0x013f, B:59:0x014f, B:66:0x016e, B:68:0x017e, B:75:0x019d, B:77:0x01ad, B:84:0x01cc, B:86:0x01dc, B:93:0x01fb, B:100:0x0224, B:102:0x0234), top: B:123:0x000f, inners: #1 }] */
                        /* JADX WARN: Removed duplicated region for block: B:49:0x0112 A[Catch: all -> 0x0267, TRY_LEAVE, TryCatch #2 {all -> 0x0267, blocks: (B:3:0x000f, B:5:0x001e, B:7:0x0035, B:9:0x003d, B:108:0x0243, B:109:0x0246, B:10:0x0043, B:12:0x0049, B:14:0x0060, B:16:0x0068, B:17:0x006e, B:19:0x0074, B:21:0x0085, B:23:0x008d, B:24:0x0093, B:26:0x0099, B:30:0x00b4, B:32:0x00bc, B:33:0x00c2, B:35:0x00c8, B:37:0x00d9, B:39:0x00e1, B:40:0x00e7, B:42:0x00ed, B:44:0x00fe, B:46:0x0106, B:47:0x010c, B:49:0x0112, B:51:0x0123, B:53:0x012b, B:54:0x0131, B:56:0x0137, B:60:0x0152, B:62:0x015a, B:63:0x0160, B:65:0x0166, B:69:0x0181, B:71:0x0189, B:72:0x018f, B:74:0x0195, B:78:0x01b0, B:80:0x01b8, B:81:0x01be, B:83:0x01c4, B:87:0x01df, B:89:0x01e7, B:90:0x01ed, B:92:0x01f3, B:94:0x0208, B:96:0x0210, B:97:0x0216, B:99:0x021c, B:110:0x0247, B:112:0x024f, B:113:0x0255, B:115:0x025f, B:6:0x0026, B:106:0x0241, B:13:0x0051, B:20:0x007c, B:27:0x00a1, B:29:0x00b1, B:103:0x0238, B:104:0x023f, B:36:0x00d0, B:43:0x00f5, B:50:0x011a, B:57:0x013f, B:59:0x014f, B:66:0x016e, B:68:0x017e, B:75:0x019d, B:77:0x01ad, B:84:0x01cc, B:86:0x01dc, B:93:0x01fb, B:100:0x0224, B:102:0x0234), top: B:123:0x000f, inners: #1 }] */
                        /* JADX WARN: Removed duplicated region for block: B:56:0x0137 A[Catch: all -> 0x0267, TRY_LEAVE, TryCatch #2 {all -> 0x0267, blocks: (B:3:0x000f, B:5:0x001e, B:7:0x0035, B:9:0x003d, B:108:0x0243, B:109:0x0246, B:10:0x0043, B:12:0x0049, B:14:0x0060, B:16:0x0068, B:17:0x006e, B:19:0x0074, B:21:0x0085, B:23:0x008d, B:24:0x0093, B:26:0x0099, B:30:0x00b4, B:32:0x00bc, B:33:0x00c2, B:35:0x00c8, B:37:0x00d9, B:39:0x00e1, B:40:0x00e7, B:42:0x00ed, B:44:0x00fe, B:46:0x0106, B:47:0x010c, B:49:0x0112, B:51:0x0123, B:53:0x012b, B:54:0x0131, B:56:0x0137, B:60:0x0152, B:62:0x015a, B:63:0x0160, B:65:0x0166, B:69:0x0181, B:71:0x0189, B:72:0x018f, B:74:0x0195, B:78:0x01b0, B:80:0x01b8, B:81:0x01be, B:83:0x01c4, B:87:0x01df, B:89:0x01e7, B:90:0x01ed, B:92:0x01f3, B:94:0x0208, B:96:0x0210, B:97:0x0216, B:99:0x021c, B:110:0x0247, B:112:0x024f, B:113:0x0255, B:115:0x025f, B:6:0x0026, B:106:0x0241, B:13:0x0051, B:20:0x007c, B:27:0x00a1, B:29:0x00b1, B:103:0x0238, B:104:0x023f, B:36:0x00d0, B:43:0x00f5, B:50:0x011a, B:57:0x013f, B:59:0x014f, B:66:0x016e, B:68:0x017e, B:75:0x019d, B:77:0x01ad, B:84:0x01cc, B:86:0x01dc, B:93:0x01fb, B:100:0x0224, B:102:0x0234), top: B:123:0x000f, inners: #1 }] */
                        /* JADX WARN: Removed duplicated region for block: B:63:0x0160 A[Catch: all -> 0x0267, TryCatch #2 {all -> 0x0267, blocks: (B:3:0x000f, B:5:0x001e, B:7:0x0035, B:9:0x003d, B:108:0x0243, B:109:0x0246, B:10:0x0043, B:12:0x0049, B:14:0x0060, B:16:0x0068, B:17:0x006e, B:19:0x0074, B:21:0x0085, B:23:0x008d, B:24:0x0093, B:26:0x0099, B:30:0x00b4, B:32:0x00bc, B:33:0x00c2, B:35:0x00c8, B:37:0x00d9, B:39:0x00e1, B:40:0x00e7, B:42:0x00ed, B:44:0x00fe, B:46:0x0106, B:47:0x010c, B:49:0x0112, B:51:0x0123, B:53:0x012b, B:54:0x0131, B:56:0x0137, B:60:0x0152, B:62:0x015a, B:63:0x0160, B:65:0x0166, B:69:0x0181, B:71:0x0189, B:72:0x018f, B:74:0x0195, B:78:0x01b0, B:80:0x01b8, B:81:0x01be, B:83:0x01c4, B:87:0x01df, B:89:0x01e7, B:90:0x01ed, B:92:0x01f3, B:94:0x0208, B:96:0x0210, B:97:0x0216, B:99:0x021c, B:110:0x0247, B:112:0x024f, B:113:0x0255, B:115:0x025f, B:6:0x0026, B:106:0x0241, B:13:0x0051, B:20:0x007c, B:27:0x00a1, B:29:0x00b1, B:103:0x0238, B:104:0x023f, B:36:0x00d0, B:43:0x00f5, B:50:0x011a, B:57:0x013f, B:59:0x014f, B:66:0x016e, B:68:0x017e, B:75:0x019d, B:77:0x01ad, B:84:0x01cc, B:86:0x01dc, B:93:0x01fb, B:100:0x0224, B:102:0x0234), top: B:123:0x000f, inners: #1 }] */
                        /* JADX WARN: Removed duplicated region for block: B:65:0x0166 A[Catch: all -> 0x0267, TRY_LEAVE, TryCatch #2 {all -> 0x0267, blocks: (B:3:0x000f, B:5:0x001e, B:7:0x0035, B:9:0x003d, B:108:0x0243, B:109:0x0246, B:10:0x0043, B:12:0x0049, B:14:0x0060, B:16:0x0068, B:17:0x006e, B:19:0x0074, B:21:0x0085, B:23:0x008d, B:24:0x0093, B:26:0x0099, B:30:0x00b4, B:32:0x00bc, B:33:0x00c2, B:35:0x00c8, B:37:0x00d9, B:39:0x00e1, B:40:0x00e7, B:42:0x00ed, B:44:0x00fe, B:46:0x0106, B:47:0x010c, B:49:0x0112, B:51:0x0123, B:53:0x012b, B:54:0x0131, B:56:0x0137, B:60:0x0152, B:62:0x015a, B:63:0x0160, B:65:0x0166, B:69:0x0181, B:71:0x0189, B:72:0x018f, B:74:0x0195, B:78:0x01b0, B:80:0x01b8, B:81:0x01be, B:83:0x01c4, B:87:0x01df, B:89:0x01e7, B:90:0x01ed, B:92:0x01f3, B:94:0x0208, B:96:0x0210, B:97:0x0216, B:99:0x021c, B:110:0x0247, B:112:0x024f, B:113:0x0255, B:115:0x025f, B:6:0x0026, B:106:0x0241, B:13:0x0051, B:20:0x007c, B:27:0x00a1, B:29:0x00b1, B:103:0x0238, B:104:0x023f, B:36:0x00d0, B:43:0x00f5, B:50:0x011a, B:57:0x013f, B:59:0x014f, B:66:0x016e, B:68:0x017e, B:75:0x019d, B:77:0x01ad, B:84:0x01cc, B:86:0x01dc, B:93:0x01fb, B:100:0x0224, B:102:0x0234), top: B:123:0x000f, inners: #1 }] */
                        /* JADX WARN: Removed duplicated region for block: B:72:0x018f A[Catch: all -> 0x0267, TryCatch #2 {all -> 0x0267, blocks: (B:3:0x000f, B:5:0x001e, B:7:0x0035, B:9:0x003d, B:108:0x0243, B:109:0x0246, B:10:0x0043, B:12:0x0049, B:14:0x0060, B:16:0x0068, B:17:0x006e, B:19:0x0074, B:21:0x0085, B:23:0x008d, B:24:0x0093, B:26:0x0099, B:30:0x00b4, B:32:0x00bc, B:33:0x00c2, B:35:0x00c8, B:37:0x00d9, B:39:0x00e1, B:40:0x00e7, B:42:0x00ed, B:44:0x00fe, B:46:0x0106, B:47:0x010c, B:49:0x0112, B:51:0x0123, B:53:0x012b, B:54:0x0131, B:56:0x0137, B:60:0x0152, B:62:0x015a, B:63:0x0160, B:65:0x0166, B:69:0x0181, B:71:0x0189, B:72:0x018f, B:74:0x0195, B:78:0x01b0, B:80:0x01b8, B:81:0x01be, B:83:0x01c4, B:87:0x01df, B:89:0x01e7, B:90:0x01ed, B:92:0x01f3, B:94:0x0208, B:96:0x0210, B:97:0x0216, B:99:0x021c, B:110:0x0247, B:112:0x024f, B:113:0x0255, B:115:0x025f, B:6:0x0026, B:106:0x0241, B:13:0x0051, B:20:0x007c, B:27:0x00a1, B:29:0x00b1, B:103:0x0238, B:104:0x023f, B:36:0x00d0, B:43:0x00f5, B:50:0x011a, B:57:0x013f, B:59:0x014f, B:66:0x016e, B:68:0x017e, B:75:0x019d, B:77:0x01ad, B:84:0x01cc, B:86:0x01dc, B:93:0x01fb, B:100:0x0224, B:102:0x0234), top: B:123:0x000f, inners: #1 }] */
                        /* JADX WARN: Removed duplicated region for block: B:74:0x0195 A[Catch: all -> 0x0267, TRY_LEAVE, TryCatch #2 {all -> 0x0267, blocks: (B:3:0x000f, B:5:0x001e, B:7:0x0035, B:9:0x003d, B:108:0x0243, B:109:0x0246, B:10:0x0043, B:12:0x0049, B:14:0x0060, B:16:0x0068, B:17:0x006e, B:19:0x0074, B:21:0x0085, B:23:0x008d, B:24:0x0093, B:26:0x0099, B:30:0x00b4, B:32:0x00bc, B:33:0x00c2, B:35:0x00c8, B:37:0x00d9, B:39:0x00e1, B:40:0x00e7, B:42:0x00ed, B:44:0x00fe, B:46:0x0106, B:47:0x010c, B:49:0x0112, B:51:0x0123, B:53:0x012b, B:54:0x0131, B:56:0x0137, B:60:0x0152, B:62:0x015a, B:63:0x0160, B:65:0x0166, B:69:0x0181, B:71:0x0189, B:72:0x018f, B:74:0x0195, B:78:0x01b0, B:80:0x01b8, B:81:0x01be, B:83:0x01c4, B:87:0x01df, B:89:0x01e7, B:90:0x01ed, B:92:0x01f3, B:94:0x0208, B:96:0x0210, B:97:0x0216, B:99:0x021c, B:110:0x0247, B:112:0x024f, B:113:0x0255, B:115:0x025f, B:6:0x0026, B:106:0x0241, B:13:0x0051, B:20:0x007c, B:27:0x00a1, B:29:0x00b1, B:103:0x0238, B:104:0x023f, B:36:0x00d0, B:43:0x00f5, B:50:0x011a, B:57:0x013f, B:59:0x014f, B:66:0x016e, B:68:0x017e, B:75:0x019d, B:77:0x01ad, B:84:0x01cc, B:86:0x01dc, B:93:0x01fb, B:100:0x0224, B:102:0x0234), top: B:123:0x000f, inners: #1 }] */
                        /* JADX WARN: Removed duplicated region for block: B:81:0x01be A[Catch: all -> 0x0267, TryCatch #2 {all -> 0x0267, blocks: (B:3:0x000f, B:5:0x001e, B:7:0x0035, B:9:0x003d, B:108:0x0243, B:109:0x0246, B:10:0x0043, B:12:0x0049, B:14:0x0060, B:16:0x0068, B:17:0x006e, B:19:0x0074, B:21:0x0085, B:23:0x008d, B:24:0x0093, B:26:0x0099, B:30:0x00b4, B:32:0x00bc, B:33:0x00c2, B:35:0x00c8, B:37:0x00d9, B:39:0x00e1, B:40:0x00e7, B:42:0x00ed, B:44:0x00fe, B:46:0x0106, B:47:0x010c, B:49:0x0112, B:51:0x0123, B:53:0x012b, B:54:0x0131, B:56:0x0137, B:60:0x0152, B:62:0x015a, B:63:0x0160, B:65:0x0166, B:69:0x0181, B:71:0x0189, B:72:0x018f, B:74:0x0195, B:78:0x01b0, B:80:0x01b8, B:81:0x01be, B:83:0x01c4, B:87:0x01df, B:89:0x01e7, B:90:0x01ed, B:92:0x01f3, B:94:0x0208, B:96:0x0210, B:97:0x0216, B:99:0x021c, B:110:0x0247, B:112:0x024f, B:113:0x0255, B:115:0x025f, B:6:0x0026, B:106:0x0241, B:13:0x0051, B:20:0x007c, B:27:0x00a1, B:29:0x00b1, B:103:0x0238, B:104:0x023f, B:36:0x00d0, B:43:0x00f5, B:50:0x011a, B:57:0x013f, B:59:0x014f, B:66:0x016e, B:68:0x017e, B:75:0x019d, B:77:0x01ad, B:84:0x01cc, B:86:0x01dc, B:93:0x01fb, B:100:0x0224, B:102:0x0234), top: B:123:0x000f, inners: #1 }] */
                        /* JADX WARN: Removed duplicated region for block: B:83:0x01c4 A[Catch: all -> 0x0267, TRY_LEAVE, TryCatch #2 {all -> 0x0267, blocks: (B:3:0x000f, B:5:0x001e, B:7:0x0035, B:9:0x003d, B:108:0x0243, B:109:0x0246, B:10:0x0043, B:12:0x0049, B:14:0x0060, B:16:0x0068, B:17:0x006e, B:19:0x0074, B:21:0x0085, B:23:0x008d, B:24:0x0093, B:26:0x0099, B:30:0x00b4, B:32:0x00bc, B:33:0x00c2, B:35:0x00c8, B:37:0x00d9, B:39:0x00e1, B:40:0x00e7, B:42:0x00ed, B:44:0x00fe, B:46:0x0106, B:47:0x010c, B:49:0x0112, B:51:0x0123, B:53:0x012b, B:54:0x0131, B:56:0x0137, B:60:0x0152, B:62:0x015a, B:63:0x0160, B:65:0x0166, B:69:0x0181, B:71:0x0189, B:72:0x018f, B:74:0x0195, B:78:0x01b0, B:80:0x01b8, B:81:0x01be, B:83:0x01c4, B:87:0x01df, B:89:0x01e7, B:90:0x01ed, B:92:0x01f3, B:94:0x0208, B:96:0x0210, B:97:0x0216, B:99:0x021c, B:110:0x0247, B:112:0x024f, B:113:0x0255, B:115:0x025f, B:6:0x0026, B:106:0x0241, B:13:0x0051, B:20:0x007c, B:27:0x00a1, B:29:0x00b1, B:103:0x0238, B:104:0x023f, B:36:0x00d0, B:43:0x00f5, B:50:0x011a, B:57:0x013f, B:59:0x014f, B:66:0x016e, B:68:0x017e, B:75:0x019d, B:77:0x01ad, B:84:0x01cc, B:86:0x01dc, B:93:0x01fb, B:100:0x0224, B:102:0x0234), top: B:123:0x000f, inners: #1 }] */
                        /* JADX WARN: Removed duplicated region for block: B:90:0x01ed A[Catch: all -> 0x0267, TryCatch #2 {all -> 0x0267, blocks: (B:3:0x000f, B:5:0x001e, B:7:0x0035, B:9:0x003d, B:108:0x0243, B:109:0x0246, B:10:0x0043, B:12:0x0049, B:14:0x0060, B:16:0x0068, B:17:0x006e, B:19:0x0074, B:21:0x0085, B:23:0x008d, B:24:0x0093, B:26:0x0099, B:30:0x00b4, B:32:0x00bc, B:33:0x00c2, B:35:0x00c8, B:37:0x00d9, B:39:0x00e1, B:40:0x00e7, B:42:0x00ed, B:44:0x00fe, B:46:0x0106, B:47:0x010c, B:49:0x0112, B:51:0x0123, B:53:0x012b, B:54:0x0131, B:56:0x0137, B:60:0x0152, B:62:0x015a, B:63:0x0160, B:65:0x0166, B:69:0x0181, B:71:0x0189, B:72:0x018f, B:74:0x0195, B:78:0x01b0, B:80:0x01b8, B:81:0x01be, B:83:0x01c4, B:87:0x01df, B:89:0x01e7, B:90:0x01ed, B:92:0x01f3, B:94:0x0208, B:96:0x0210, B:97:0x0216, B:99:0x021c, B:110:0x0247, B:112:0x024f, B:113:0x0255, B:115:0x025f, B:6:0x0026, B:106:0x0241, B:13:0x0051, B:20:0x007c, B:27:0x00a1, B:29:0x00b1, B:103:0x0238, B:104:0x023f, B:36:0x00d0, B:43:0x00f5, B:50:0x011a, B:57:0x013f, B:59:0x014f, B:66:0x016e, B:68:0x017e, B:75:0x019d, B:77:0x01ad, B:84:0x01cc, B:86:0x01dc, B:93:0x01fb, B:100:0x0224, B:102:0x0234), top: B:123:0x000f, inners: #1 }] */
                        /* JADX WARN: Removed duplicated region for block: B:92:0x01f3 A[Catch: all -> 0x0267, TRY_LEAVE, TryCatch #2 {all -> 0x0267, blocks: (B:3:0x000f, B:5:0x001e, B:7:0x0035, B:9:0x003d, B:108:0x0243, B:109:0x0246, B:10:0x0043, B:12:0x0049, B:14:0x0060, B:16:0x0068, B:17:0x006e, B:19:0x0074, B:21:0x0085, B:23:0x008d, B:24:0x0093, B:26:0x0099, B:30:0x00b4, B:32:0x00bc, B:33:0x00c2, B:35:0x00c8, B:37:0x00d9, B:39:0x00e1, B:40:0x00e7, B:42:0x00ed, B:44:0x00fe, B:46:0x0106, B:47:0x010c, B:49:0x0112, B:51:0x0123, B:53:0x012b, B:54:0x0131, B:56:0x0137, B:60:0x0152, B:62:0x015a, B:63:0x0160, B:65:0x0166, B:69:0x0181, B:71:0x0189, B:72:0x018f, B:74:0x0195, B:78:0x01b0, B:80:0x01b8, B:81:0x01be, B:83:0x01c4, B:87:0x01df, B:89:0x01e7, B:90:0x01ed, B:92:0x01f3, B:94:0x0208, B:96:0x0210, B:97:0x0216, B:99:0x021c, B:110:0x0247, B:112:0x024f, B:113:0x0255, B:115:0x025f, B:6:0x0026, B:106:0x0241, B:13:0x0051, B:20:0x007c, B:27:0x00a1, B:29:0x00b1, B:103:0x0238, B:104:0x023f, B:36:0x00d0, B:43:0x00f5, B:50:0x011a, B:57:0x013f, B:59:0x014f, B:66:0x016e, B:68:0x017e, B:75:0x019d, B:77:0x01ad, B:84:0x01cc, B:86:0x01dc, B:93:0x01fb, B:100:0x0224, B:102:0x0234), top: B:123:0x000f, inners: #1 }] */
                        /* JADX WARN: Removed duplicated region for block: B:99:0x021c A[Catch: all -> 0x0267, TRY_LEAVE, TryCatch #2 {all -> 0x0267, blocks: (B:3:0x000f, B:5:0x001e, B:7:0x0035, B:9:0x003d, B:108:0x0243, B:109:0x0246, B:10:0x0043, B:12:0x0049, B:14:0x0060, B:16:0x0068, B:17:0x006e, B:19:0x0074, B:21:0x0085, B:23:0x008d, B:24:0x0093, B:26:0x0099, B:30:0x00b4, B:32:0x00bc, B:33:0x00c2, B:35:0x00c8, B:37:0x00d9, B:39:0x00e1, B:40:0x00e7, B:42:0x00ed, B:44:0x00fe, B:46:0x0106, B:47:0x010c, B:49:0x0112, B:51:0x0123, B:53:0x012b, B:54:0x0131, B:56:0x0137, B:60:0x0152, B:62:0x015a, B:63:0x0160, B:65:0x0166, B:69:0x0181, B:71:0x0189, B:72:0x018f, B:74:0x0195, B:78:0x01b0, B:80:0x01b8, B:81:0x01be, B:83:0x01c4, B:87:0x01df, B:89:0x01e7, B:90:0x01ed, B:92:0x01f3, B:94:0x0208, B:96:0x0210, B:97:0x0216, B:99:0x021c, B:110:0x0247, B:112:0x024f, B:113:0x0255, B:115:0x025f, B:6:0x0026, B:106:0x0241, B:13:0x0051, B:20:0x007c, B:27:0x00a1, B:29:0x00b1, B:103:0x0238, B:104:0x023f, B:36:0x00d0, B:43:0x00f5, B:50:0x011a, B:57:0x013f, B:59:0x014f, B:66:0x016e, B:68:0x017e, B:75:0x019d, B:77:0x01ad, B:84:0x01cc, B:86:0x01dc, B:93:0x01fb, B:100:0x0224, B:102:0x0234), top: B:123:0x000f, inners: #1 }] */
                        @Override // p000X.C4KF
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public ArrayList B0I() {
                            Object obj;
                            String str2;
                            AtomicInteger atomicInteger = C1Y5.A04;
                            atomicInteger.getAndIncrement();
                            C1YE c1ye = this.A0U;
                            c1ye.A05("messaging.threadlist.threadmetadataprovider.ThreadMetadataProviderInterfaceSpec", "getMetadataProvider");
                            try {
                                ArrayList arrayList = new ArrayList(A00());
                                try {
                                    if (A04()) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.newfriendbump.threaditem.threadmetadataprovider.ThreadMetadataProviderImplementation", "getMetadataProvider");
                                        try {
                                            arrayList.add((C52422Uh) this.A04.A00.A00.get());
                                            long j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, 820237276);
                                            }
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    }
                                    if (A03()) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.marketplace.inboxtags.threadmetadataprovider.ThreadMetadataProviderImplementation", "getMetadataProvider");
                                        arrayList.add((C52452Uk) this.A03.A00.A00.get());
                                        long j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                            C0CT.A00(j2, 820237276);
                                        }
                                    }
                                    if (A05()) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.notify.mute.threadmetadataprovider.MuteThreadMetadataProviderImplementation", "getMetadataProvider");
                                        arrayList.add(this.A05.A00());
                                        long j3 = c1ye.A00;
                                        if (Systrace.A0F(j3)) {
                                            C0CT.A00(j3, 820237276);
                                        }
                                    }
                                    if (A07()) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.threadlist.core.threadmetadata.pinned.PinnedThreadMetadataProviderImplementation", "getMetadataProvider");
                                        obj = (C52492Uo) this.A07.A00.A00.get();
                                        str2 = "null cannot be cast to non-null type com.facebook.xapp.messaging.threadlist.thread.syncprotocol.metadataprovider.ThreadMetadataProvider<out com.facebook.xapp.messaging.threadlist.thread.row.model.api.ThreadMetadata>";
                                        if (obj != null) {
                                            arrayList.add(obj);
                                            long j4 = c1ye.A00;
                                            if (Systrace.A0F(j4)) {
                                                C0CT.A00(j4, 820237276);
                                            }
                                            if (A09()) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.threadlist.core.threadmetadata.seenheads.SeenHeadsProviderImplementation", "getMetadataProvider");
                                                arrayList.add(this.A09.A00());
                                                long j5 = c1ye.A00;
                                                if (Systrace.A0F(j5)) {
                                                    C0CT.A00(j5, 820237276);
                                                }
                                            }
                                            if (A0A()) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.threadlist.core.threadmetadata.sendstate.SendStateProviderImplementation", "getMetadataProvider");
                                                arrayList.add(this.A0A.A00());
                                                long j6 = c1ye.A00;
                                                if (Systrace.A0F(j6)) {
                                                    C0CT.A00(j6, 820237276);
                                                }
                                            }
                                            if (A0B()) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.threadlist.core.threadmetadata.timestamp.TimestampImplementation", "getMetadataProvider");
                                                arrayList.add(this.A0B.A00());
                                                long j7 = c1ye.A00;
                                                if (Systrace.A0F(j7)) {
                                                    C0CT.A00(j7, 820237276);
                                                }
                                            }
                                            if (!A02()) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.communitymessaging.bumpedthreads.threadsnippet.ThreadSnippetImplementation", "getMetadataProvider");
                                                obj = (C52522Uy) this.A02.A00.A00.get();
                                                str2 = "null cannot be cast to non-null type com.facebook.xapp.messaging.threadlist.thread.syncprotocol.metadataprovider.ThreadMetadataProvider<out com.facebook.xapp.messaging.threadlist.thread.row.model.api.ThreadMetadata>";
                                                if (obj != null) {
                                                    arrayList.add(obj);
                                                    long j8 = c1ye.A00;
                                                    if (Systrace.A0F(j8)) {
                                                        C0CT.A00(j8, 820237276);
                                                    }
                                                    if (!A01()) {
                                                        atomicInteger.getAndIncrement();
                                                        c1ye.A04("messaging.channels.pause.pausedthreadmetadataprovider.PausedThreadMetaDataProviderImplementation", "getMetadataProvider");
                                                        obj = (C2Uz) this.A01.A00.A00.get();
                                                        str2 = "null cannot be cast to non-null type com.facebook.xapp.messaging.threadlist.thread.syncprotocol.metadataprovider.ThreadMetadataProvider<out com.facebook.xapp.messaging.threadlist.thread.row.model.api.ThreadMetadata>";
                                                        if (obj != null) {
                                                            arrayList.add(obj);
                                                            long j9 = c1ye.A00;
                                                            if (Systrace.A0F(j9)) {
                                                                C0CT.A00(j9, 820237276);
                                                            }
                                                            if (!A06()) {
                                                                atomicInteger.getAndIncrement();
                                                                c1ye.A04("messaging.threadlist.core.threadmetadata.disappearingmessage.DisappearingMessageThreadMetadataProviderImplementation", "getMetadataProvider");
                                                                obj = (C2V0) this.A06.A00.A00.get();
                                                                str2 = "null cannot be cast to non-null type com.facebook.xapp.messaging.threadlist.thread.syncprotocol.metadataprovider.ThreadMetadataProvider<out com.facebook.xapp.messaging.threadlist.thread.row.model.api.ThreadMetadata>";
                                                                if (obj != null) {
                                                                    arrayList.add(obj);
                                                                    long j10 = c1ye.A00;
                                                                    if (Systrace.A0F(j10)) {
                                                                        C0CT.A00(j10, 820237276);
                                                                    }
                                                                    if (A08()) {
                                                                        if (A0D()) {
                                                                        }
                                                                        if (A0C()) {
                                                                        }
                                                                        while (arrayList.size() < A00()) {
                                                                        }
                                                                        return arrayList;
                                                                    }
                                                                    atomicInteger.getAndIncrement();
                                                                    c1ye.A04("messaging.threadlist.core.threadmetadata.readreceipt.ReadReceiptThreadMetadataProviderImplementation", "getMetadataProvider");
                                                                    obj = (C2V2) this.A08.A00.A00.get();
                                                                    str2 = "null cannot be cast to non-null type com.facebook.xapp.messaging.threadlist.thread.syncprotocol.metadataprovider.ThreadMetadataProvider<out com.facebook.xapp.messaging.threadlist.thread.row.model.api.ThreadMetadata>";
                                                                    if (obj != null) {
                                                                        arrayList.add(obj);
                                                                        long j11 = c1ye.A00;
                                                                        if (Systrace.A0F(j11)) {
                                                                            C0CT.A00(j11, 820237276);
                                                                        }
                                                                        if (A0D()) {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye.A04("messaging.wellbeing.unknowncontact.messagerequests.threadlist.threadmetadata.ThreadMetadataImplementation", "getMetadataProvider");
                                                                            arrayList.add((C2V4) this.A0D.A01.getValue());
                                                                            long j12 = c1ye.A00;
                                                                            if (Systrace.A0F(j12)) {
                                                                                C0CT.A00(j12, 820237276);
                                                                            }
                                                                        }
                                                                        if (A0C()) {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye.A04("messaging.threadlist.core.threadmetadata.unread.UnreadMessageImplementation", "getMetadataProvider");
                                                                            obj = (C2V6) this.A0C.A00.A00.get();
                                                                            str2 = "null cannot be cast to non-null type com.facebook.xapp.messaging.threadlist.thread.syncprotocol.metadataprovider.ThreadMetadataProvider<out com.facebook.xapp.messaging.threadlist.thread.row.model.api.ThreadMetadata>";
                                                                            if (obj != null) {
                                                                                arrayList.add(obj);
                                                                                long j13 = c1ye.A00;
                                                                                if (Systrace.A0F(j13)) {
                                                                                    C0CT.A00(j13, 820237276);
                                                                                }
                                                                            }
                                                                        }
                                                                        while (arrayList.size() < A00()) {
                                                                            arrayList.add(null);
                                                                        }
                                                                        return arrayList;
                                                                    }
                                                                }
                                                            } else if (A08()) {
                                                            }
                                                        }
                                                    } else if (!A06()) {
                                                    }
                                                }
                                            } else if (!A01()) {
                                            }
                                        }
                                    } else {
                                        if (A09()) {
                                        }
                                        if (A0A()) {
                                        }
                                        if (A0B()) {
                                        }
                                        if (!A02()) {
                                        }
                                    }
                                    C24750yX.A0K(obj, str2);
                                    throw C0RU.createAndThrow();
                                } catch (Throwable th) {
                                    C18P.A18(c1ye);
                                    throw th;
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case 1487485112:
                if (str.equals("CommunityChannelList")) {
                    c4kf = new C4KF(context, fbUserSession, enumC35341fo) { // from class: X.3P7
                        public PausedThreadMetaDataProviderImplementation A01;
                        public MuteThreadMetadataProviderImplementation A02;
                        public PinnedThreadMetadataProviderImplementation A03;
                        public SendStateProviderImplementation A04;
                        public TextStyleProviderImplementation A05;
                        public TimestampImplementation A06;
                        public Object A07;
                        public Object A08;
                        public Object A09;
                        public Object A0A;
                        public Object A0B;
                        public Object A0C;
                        public final Context A0D;
                        public final FbUserSession A0E;
                        public final EnumC35341fo A0H;
                        public final C4H2 A0F = C1Y9.A02;
                        public int A00 = -1;
                        public final C1YE A0G = C1YE.A01;

                        {
                            this.A0D = context;
                            this.A0E = fbUserSession;
                            this.A0H = enumC35341fo;
                        }

                        /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
                        private int A00() {
                            int i = this.A00;
                            int i2 = i;
                            if (i == -1) {
                                ?? A1N = AnonymousClass001.A1N(A03() ? 1 : 0);
                                int i3 = A1N;
                                if (A02()) {
                                    i3 = A1N + 1;
                                }
                                int i4 = i3;
                                if (A04()) {
                                    i4 = i3 + 1;
                                }
                                int i5 = i4;
                                if (A06()) {
                                    i5 = i4 + 1;
                                }
                                int i6 = i5;
                                if (A01()) {
                                    i6 = i5 + 1;
                                }
                                int i7 = i6;
                                if (A05()) {
                                    i7 = i6 + 1;
                                }
                                this.A00 = i7;
                                i2 = i7;
                            }
                            return i2;
                        }

                        private boolean A01() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            if (this.A07 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0G;
                                c1ye.A02("messaging.channels.pause.pausedthreadmetadataprovider.PausedThreadMetaDataProviderImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0F.BZU("com.facebook.messaging.channels.plugins.pause.ChannelsPauseKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (C2Ua.A00 != i || (bool = C2Ua.A01) == null) ? C2Ua.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            this.A01 = new PausedThreadMetaDataProviderImplementation(this.A0D);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A07 = obj;
                                    } catch (Exception e) {
                                        this.A07 = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A07 != C1Y5.A03;
                        }

                        private boolean A02() {
                            Object obj;
                            if (this.A08 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0G;
                                c1ye.A02("messaging.notify.mute.threadmetadataprovider.MuteThreadMetadataProviderImplementation");
                                try {
                                    try {
                                        if (C18Q.A0i(this.A0F, c1ye, atomicIntegerA15)) {
                                            this.A02 = new MuteThreadMetadataProviderImplementation(this.A0D);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A08 = obj;
                                    } catch (Exception e) {
                                        this.A08 = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A08 != C1Y5.A03;
                        }

                        private boolean A03() {
                            Object obj;
                            if (this.A09 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0G;
                                c1ye.A02("messaging.threadlist.core.threadmetadata.pinned.PinnedThreadMetadataProviderImplementation");
                                try {
                                    try {
                                        if (C18Q.A0d(this.A0F, c1ye, "com.facebook.messaging.threadlist.plugins.core.ThreadlistCoreKillSwitch", atomicIntegerA15)) {
                                            this.A03 = new PinnedThreadMetadataProviderImplementation(this.A0D);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A09 = obj;
                                    } catch (Exception e) {
                                        this.A09 = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A09 != C1Y5.A03;
                        }

                        private boolean A04() {
                            Object obj;
                            if (this.A0A == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0G;
                                c1ye.A02("messaging.threadlist.core.threadmetadata.sendstate.SendStateProviderImplementation");
                                try {
                                    try {
                                        if (C18Q.A0d(this.A0F, c1ye, "com.facebook.messaging.threadlist.plugins.core.ThreadlistCoreKillSwitch", atomicIntegerA15)) {
                                            this.A04 = new SendStateProviderImplementation(this.A0E, this.A0D);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A0A = obj;
                                    } catch (Exception e) {
                                        this.A0A = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A0A != C1Y5.A03;
                        }

                        private boolean A05() {
                            Object obj;
                            if (this.A0B == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0G;
                                c1ye.A02("messaging.threadlist.core.threadmetadata.textstyle.implementation.TextStyleProviderImplementation");
                                try {
                                    try {
                                        if (C18Q.A0d(this.A0F, c1ye, "com.facebook.messaging.threadlist.plugins.core.ThreadlistCoreKillSwitch", atomicIntegerA15)) {
                                            this.A05 = new TextStyleProviderImplementation();
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A0B = obj;
                                    } catch (Exception e) {
                                        this.A0B = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A0B != C1Y5.A03;
                        }

                        private boolean A06() {
                            Object obj;
                            if (this.A0C == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0G;
                                c1ye.A02("messaging.threadlist.core.threadmetadata.timestamp.TimestampImplementation");
                                try {
                                    try {
                                        if (C18Q.A0d(this.A0F, c1ye, "com.facebook.messaging.threadlist.plugins.core.ThreadlistCoreKillSwitch", atomicIntegerA15)) {
                                            this.A06 = new TimestampImplementation(this.A0D, this.A0E, this.A0H);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A0C = obj;
                                    } catch (Exception e) {
                                        this.A0C = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A0C != C1Y5.A03;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:12:0x003e A[Catch: all -> 0x00df, TRY_LEAVE, TryCatch #2 {all -> 0x00df, blocks: (B:3:0x000e, B:5:0x001c, B:9:0x0035, B:41:0x00c6, B:42:0x00c9, B:10:0x0038, B:12:0x003e, B:14:0x004a, B:15:0x004d, B:17:0x0053, B:19:0x005f, B:20:0x0062, B:22:0x0068, B:24:0x0074, B:25:0x0077, B:27:0x007d, B:33:0x009f, B:34:0x00a2, B:36:0x00a8, B:43:0x00ca, B:44:0x00cd, B:46:0x00d7, B:6:0x0024, B:8:0x0032, B:31:0x0097, B:32:0x009e, B:39:0x00c4, B:13:0x0041, B:18:0x0056, B:23:0x006b, B:28:0x0085, B:30:0x0093, B:37:0x00b0), top: B:54:0x000e, inners: #0 }] */
                        /* JADX WARN: Removed duplicated region for block: B:17:0x0053 A[Catch: all -> 0x00df, TRY_LEAVE, TryCatch #2 {all -> 0x00df, blocks: (B:3:0x000e, B:5:0x001c, B:9:0x0035, B:41:0x00c6, B:42:0x00c9, B:10:0x0038, B:12:0x003e, B:14:0x004a, B:15:0x004d, B:17:0x0053, B:19:0x005f, B:20:0x0062, B:22:0x0068, B:24:0x0074, B:25:0x0077, B:27:0x007d, B:33:0x009f, B:34:0x00a2, B:36:0x00a8, B:43:0x00ca, B:44:0x00cd, B:46:0x00d7, B:6:0x0024, B:8:0x0032, B:31:0x0097, B:32:0x009e, B:39:0x00c4, B:13:0x0041, B:18:0x0056, B:23:0x006b, B:28:0x0085, B:30:0x0093, B:37:0x00b0), top: B:54:0x000e, inners: #0 }] */
                        /* JADX WARN: Removed duplicated region for block: B:22:0x0068 A[Catch: all -> 0x00df, TRY_LEAVE, TryCatch #2 {all -> 0x00df, blocks: (B:3:0x000e, B:5:0x001c, B:9:0x0035, B:41:0x00c6, B:42:0x00c9, B:10:0x0038, B:12:0x003e, B:14:0x004a, B:15:0x004d, B:17:0x0053, B:19:0x005f, B:20:0x0062, B:22:0x0068, B:24:0x0074, B:25:0x0077, B:27:0x007d, B:33:0x009f, B:34:0x00a2, B:36:0x00a8, B:43:0x00ca, B:44:0x00cd, B:46:0x00d7, B:6:0x0024, B:8:0x0032, B:31:0x0097, B:32:0x009e, B:39:0x00c4, B:13:0x0041, B:18:0x0056, B:23:0x006b, B:28:0x0085, B:30:0x0093, B:37:0x00b0), top: B:54:0x000e, inners: #0 }] */
                        /* JADX WARN: Removed duplicated region for block: B:27:0x007d A[Catch: all -> 0x00df, TRY_LEAVE, TryCatch #2 {all -> 0x00df, blocks: (B:3:0x000e, B:5:0x001c, B:9:0x0035, B:41:0x00c6, B:42:0x00c9, B:10:0x0038, B:12:0x003e, B:14:0x004a, B:15:0x004d, B:17:0x0053, B:19:0x005f, B:20:0x0062, B:22:0x0068, B:24:0x0074, B:25:0x0077, B:27:0x007d, B:33:0x009f, B:34:0x00a2, B:36:0x00a8, B:43:0x00ca, B:44:0x00cd, B:46:0x00d7, B:6:0x0024, B:8:0x0032, B:31:0x0097, B:32:0x009e, B:39:0x00c4, B:13:0x0041, B:18:0x0056, B:23:0x006b, B:28:0x0085, B:30:0x0093, B:37:0x00b0), top: B:54:0x000e, inners: #0 }] */
                        /* JADX WARN: Removed duplicated region for block: B:36:0x00a8 A[Catch: all -> 0x00df, TRY_LEAVE, TryCatch #2 {all -> 0x00df, blocks: (B:3:0x000e, B:5:0x001c, B:9:0x0035, B:41:0x00c6, B:42:0x00c9, B:10:0x0038, B:12:0x003e, B:14:0x004a, B:15:0x004d, B:17:0x0053, B:19:0x005f, B:20:0x0062, B:22:0x0068, B:24:0x0074, B:25:0x0077, B:27:0x007d, B:33:0x009f, B:34:0x00a2, B:36:0x00a8, B:43:0x00ca, B:44:0x00cd, B:46:0x00d7, B:6:0x0024, B:8:0x0032, B:31:0x0097, B:32:0x009e, B:39:0x00c4, B:13:0x0041, B:18:0x0056, B:23:0x006b, B:28:0x0085, B:30:0x0093, B:37:0x00b0), top: B:54:0x000e, inners: #0 }] */
                        /* JADX WARN: Removed duplicated region for block: B:46:0x00d7 A[Catch: all -> 0x00df, LOOP:0: B:44:0x00cd->B:46:0x00d7, LOOP_END, TRY_LEAVE, TryCatch #2 {all -> 0x00df, blocks: (B:3:0x000e, B:5:0x001c, B:9:0x0035, B:41:0x00c6, B:42:0x00c9, B:10:0x0038, B:12:0x003e, B:14:0x004a, B:15:0x004d, B:17:0x0053, B:19:0x005f, B:20:0x0062, B:22:0x0068, B:24:0x0074, B:25:0x0077, B:27:0x007d, B:33:0x009f, B:34:0x00a2, B:36:0x00a8, B:43:0x00ca, B:44:0x00cd, B:46:0x00d7, B:6:0x0024, B:8:0x0032, B:31:0x0097, B:32:0x009e, B:39:0x00c4, B:13:0x0041, B:18:0x0056, B:23:0x006b, B:28:0x0085, B:30:0x0093, B:37:0x00b0), top: B:54:0x000e, inners: #0 }] */
                        @Override // p000X.C4KF
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public ArrayList B0I() {
                            Object obj;
                            String str2;
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0G;
                            c1ye.A05("messaging.threadlist.threadmetadataprovider.ThreadMetadataProviderInterfaceSpec", "getMetadataProvider");
                            try {
                                ArrayList arrayListA0u = AnonymousClass001.A0u(A00());
                                try {
                                    if (!A03()) {
                                        if (A02()) {
                                        }
                                        if (A04()) {
                                        }
                                        if (A06()) {
                                        }
                                        if (A01()) {
                                        }
                                        if (A05()) {
                                        }
                                        while (arrayListA0u.size() < A00()) {
                                        }
                                        return arrayListA0u;
                                    }
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.threadlist.core.threadmetadata.pinned.PinnedThreadMetadataProviderImplementation", "getMetadataProvider");
                                    try {
                                        obj = (C52492Uo) C273418w.A0D(this.A03.A00);
                                        str2 = "null cannot be cast to non-null type com.facebook.xapp.messaging.threadlist.thread.syncprotocol.metadataprovider.ThreadMetadataProvider<out com.facebook.xapp.messaging.threadlist.thread.row.model.api.ThreadMetadata>";
                                        if (obj != null) {
                                            arrayListA0u.add(obj);
                                            C18P.A18(c1ye);
                                            if (A02()) {
                                                C18O.A1F(c1ye, atomicIntegerA15);
                                                arrayListA0u.add(this.A02.A00());
                                                C18P.A18(c1ye);
                                            }
                                            if (A04()) {
                                                C18O.A1C(c1ye, atomicIntegerA15);
                                                arrayListA0u.add(this.A04.A00());
                                                C18P.A18(c1ye);
                                            }
                                            if (A06()) {
                                                C18O.A1G(c1ye, atomicIntegerA15);
                                                arrayListA0u.add(this.A06.A00());
                                                C18P.A18(c1ye);
                                            }
                                            if (A01()) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A04("messaging.channels.pause.pausedthreadmetadataprovider.PausedThreadMetaDataProviderImplementation", "getMetadataProvider");
                                                obj = (C2Uz) C273418w.A0D(this.A01.A00);
                                                str2 = "null cannot be cast to non-null type com.facebook.xapp.messaging.threadlist.thread.syncprotocol.metadataprovider.ThreadMetadataProvider<out com.facebook.xapp.messaging.threadlist.thread.row.model.api.ThreadMetadata>";
                                                if (obj != null) {
                                                    arrayListA0u.add(obj);
                                                    C18P.A18(c1ye);
                                                }
                                            }
                                            if (A05()) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A04("messaging.threadlist.core.threadmetadata.textstyle.implementation.TextStyleProviderImplementation", "getMetadataProvider");
                                                C3UY c3uy = (C3UY) C273418w.A0D(this.A05.A00);
                                                C24750yX.A0K(c3uy, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadlist.thread.syncprotocol.metadataprovider.ThreadMetadataProvider<out com.facebook.xapp.messaging.threadlist.thread.row.model.api.ThreadMetadata>");
                                                arrayListA0u.add(c3uy);
                                            }
                                            while (arrayListA0u.size() < A00()) {
                                                arrayListA0u.add(null);
                                            }
                                            return arrayListA0u;
                                        }
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                    C24750yX.A0K(obj, str2);
                                    throw C0RU.createAndThrow();
                                } finally {
                                    C18P.A18(c1ye);
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case 1659467487:
                if (str.equals("CommunitySubThreadList")) {
                    c4kf = new C4KF(context, fbUserSession, enumC35341fo) { // from class: X.3P3
                        public MuteThreadMetadataProviderImplementation A01;
                        public TimestampImplementation A02;
                        public Object A03;
                        public Object A04;
                        public final Context A05;
                        public final FbUserSession A06;
                        public final EnumC35341fo A09;
                        public final C4H2 A07 = C1Y9.A02;
                        public int A00 = -1;
                        public final C1YE A08 = C1YE.A01;

                        {
                            this.A05 = context;
                            this.A06 = fbUserSession;
                            this.A09 = enumC35341fo;
                        }

                        private boolean A00() {
                            Object obj;
                            if (this.A03 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A08;
                                c1ye.A02("messaging.notify.mute.threadmetadataprovider.MuteThreadMetadataProviderImplementation");
                                try {
                                    try {
                                        if (C18Q.A0i(this.A07, c1ye, atomicIntegerA15)) {
                                            this.A01 = new MuteThreadMetadataProviderImplementation(this.A05);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A03 = obj;
                                    } catch (Exception e) {
                                        this.A03 = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A03 != C1Y5.A03;
                        }

                        private boolean A01() {
                            Object obj;
                            if (this.A04 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A08;
                                c1ye.A02("messaging.threadlist.core.threadmetadata.timestamp.TimestampImplementation");
                                try {
                                    try {
                                        if (C18Q.A0d(this.A07, c1ye, "com.facebook.messaging.threadlist.plugins.core.ThreadlistCoreKillSwitch", atomicIntegerA15)) {
                                            this.A02 = new TimestampImplementation(this.A05, this.A06, this.A09);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A04 = obj;
                                    } catch (Exception e) {
                                        this.A04 = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A04 != C1Y5.A03;
                        }

                        /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
                        /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
                        @Override // p000X.C4KF
                        public ArrayList B0I() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A08;
                            c1ye.A05("messaging.threadlist.threadmetadataprovider.ThreadMetadataProviderInterfaceSpec", "getMetadataProvider");
                            try {
                                int i = this.A00;
                                int i2 = i;
                                if (i == -1) {
                                    ?? A1N = AnonymousClass001.A1N(A00() ? 1 : 0);
                                    int i3 = A1N;
                                    if (A01()) {
                                        i3 = A1N + 1;
                                    }
                                    this.A00 = i3;
                                    i2 = i3;
                                }
                                ArrayList arrayListA0u = AnonymousClass001.A0u(i2);
                                try {
                                    if (A00()) {
                                        C18O.A1F(c1ye, atomicIntegerA15);
                                        try {
                                            arrayListA0u.add(this.A01.A00());
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    }
                                    if (A01()) {
                                        C18O.A1G(c1ye, atomicIntegerA15);
                                        arrayListA0u.add(this.A02.A00());
                                    }
                                    while (true) {
                                        int size = arrayListA0u.size();
                                        int i4 = this.A00;
                                        int i5 = i4;
                                        if (i4 == -1) {
                                            ?? A1N2 = AnonymousClass001.A1N(A00() ? 1 : 0);
                                            int i6 = A1N2;
                                            if (A01()) {
                                                i6 = A1N2 + 1;
                                            }
                                            this.A00 = i6;
                                            i5 = i6;
                                        }
                                        if (size >= i5) {
                                            return arrayListA0u;
                                        }
                                        arrayListA0u.add(null);
                                    }
                                } finally {
                                    C18P.A18(c1ye);
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case 1753592634:
                if (str.equals("NFBOverflowFolder")) {
                    c4kf = new C4KF(context, fbUserSession, enumC35341fo) { // from class: X.3P9
                        public com.facebook.messaging.newfriendbump.plugins.threaditem.threadmetadataprovider.ThreadMetadataProviderImplementation A01;
                        public MuteThreadMetadataProviderImplementation A02;
                        public SeenHeadsProviderImplementation A03;
                        public SendStateProviderImplementation A04;
                        public TimestampImplementation A05;
                        public UnreadMessageImplementation A06;
                        public Object A07;
                        public Object A08;
                        public Object A09;
                        public Object A0A;
                        public Object A0B;
                        public Object A0C;
                        public final Context A0D;
                        public final FbUserSession A0E;
                        public final EnumC35341fo A0H;
                        public final C4H2 A0F = C1Y9.A02;
                        public int A00 = -1;
                        public final C1YE A0G = C1YE.A01;

                        {
                            this.A0D = context;
                            this.A0E = fbUserSession;
                            this.A0H = enumC35341fo;
                        }

                        /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
                        private int A00() {
                            int i = this.A00;
                            int i2 = i;
                            if (i == -1) {
                                ?? A1N = AnonymousClass001.A1N(A01() ? 1 : 0);
                                int i3 = A1N;
                                if (A02()) {
                                    i3 = A1N + 1;
                                }
                                int i4 = i3;
                                if (A03()) {
                                    i4 = i3 + 1;
                                }
                                int i5 = i4;
                                if (A04()) {
                                    i5 = i4 + 1;
                                }
                                int i6 = i5;
                                if (A05()) {
                                    i6 = i5 + 1;
                                }
                                int i7 = i6;
                                if (A06()) {
                                    i7 = i6 + 1;
                                }
                                this.A00 = i7;
                                i2 = i7;
                            }
                            return i2;
                        }

                        private boolean A01() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            if (this.A07 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0G;
                                c1ye.A02("messaging.newfriendbump.threaditem.threadmetadataprovider.ThreadMetadataProviderImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0F.BZU("com.facebook.messaging.newfriendbump.plugins.threaditem.NewfriendbumpThreaditemKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (C2PM.A00 != i || (bool = C2PM.A01) == null) ? C2PM.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            this.A01 = new com.facebook.messaging.newfriendbump.plugins.threaditem.threadmetadataprovider.ThreadMetadataProviderImplementation(this.A0D);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A07 = obj;
                                    } catch (Exception e) {
                                        this.A07 = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A07 != C1Y5.A03;
                        }

                        private boolean A02() {
                            Object obj;
                            if (this.A08 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0G;
                                c1ye.A02("messaging.notify.mute.threadmetadataprovider.MuteThreadMetadataProviderImplementation");
                                try {
                                    try {
                                        if (C18Q.A0i(this.A0F, c1ye, atomicIntegerA15)) {
                                            this.A02 = new MuteThreadMetadataProviderImplementation(this.A0D);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A08 = obj;
                                    } catch (Exception e) {
                                        this.A08 = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A08 != C1Y5.A03;
                        }

                        private boolean A03() {
                            Object obj;
                            if (this.A09 == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0G;
                                c1ye.A02("messaging.threadlist.core.threadmetadata.seenheads.SeenHeadsProviderImplementation");
                                try {
                                    try {
                                        if (C18Q.A0d(this.A0F, c1ye, "com.facebook.messaging.threadlist.plugins.core.ThreadlistCoreKillSwitch", atomicIntegerA15)) {
                                            this.A03 = new SeenHeadsProviderImplementation(this.A0E, this.A0D);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A09 = obj;
                                    } catch (Exception e) {
                                        this.A09 = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A09 != C1Y5.A03;
                        }

                        private boolean A04() {
                            Object obj;
                            if (this.A0A == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0G;
                                c1ye.A02("messaging.threadlist.core.threadmetadata.sendstate.SendStateProviderImplementation");
                                try {
                                    try {
                                        if (C18Q.A0d(this.A0F, c1ye, "com.facebook.messaging.threadlist.plugins.core.ThreadlistCoreKillSwitch", atomicIntegerA15)) {
                                            this.A04 = new SendStateProviderImplementation(this.A0E, this.A0D);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A0A = obj;
                                    } catch (Exception e) {
                                        this.A0A = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A0A != C1Y5.A03;
                        }

                        private boolean A05() {
                            Object obj;
                            if (this.A0B == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0G;
                                c1ye.A02("messaging.threadlist.core.threadmetadata.timestamp.TimestampImplementation");
                                try {
                                    try {
                                        if (C18Q.A0d(this.A0F, c1ye, "com.facebook.messaging.threadlist.plugins.core.ThreadlistCoreKillSwitch", atomicIntegerA15)) {
                                            this.A05 = new TimestampImplementation(this.A0D, this.A0E, this.A0H);
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A0B = obj;
                                    } catch (Exception e) {
                                        this.A0B = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A0B != C1Y5.A03;
                        }

                        private boolean A06() {
                            Object obj;
                            if (this.A0C == null) {
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = this.A0G;
                                c1ye.A02("messaging.threadlist.core.threadmetadata.unread.UnreadMessageImplementation");
                                try {
                                    try {
                                        if (C18Q.A0d(this.A0F, c1ye, "com.facebook.messaging.threadlist.plugins.core.ThreadlistCoreKillSwitch", atomicIntegerA15)) {
                                            this.A06 = new UnreadMessageImplementation();
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        this.A0C = obj;
                                    } catch (Exception e) {
                                        this.A0C = C1Y5.A03;
                                        throw e;
                                    }
                                } finally {
                                    C18P.A17(c1ye);
                                }
                            }
                            return this.A0C != C1Y5.A03;
                        }

                        @Override // p000X.C4KF
                        public ArrayList B0I() {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0G;
                            c1ye.A05("messaging.threadlist.threadmetadataprovider.ThreadMetadataProviderInterfaceSpec", "getMetadataProvider");
                            try {
                                ArrayList arrayListA0u = AnonymousClass001.A0u(A00());
                                try {
                                    if (A01()) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.newfriendbump.threaditem.threadmetadataprovider.ThreadMetadataProviderImplementation", "getMetadataProvider");
                                        try {
                                            arrayListA0u.add((C52422Uh) C273418w.A0D(this.A01.A00));
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    }
                                    if (A02()) {
                                        C18O.A1F(c1ye, atomicIntegerA15);
                                        arrayListA0u.add(this.A02.A00());
                                        C18P.A18(c1ye);
                                    }
                                    if (A03()) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.threadlist.core.threadmetadata.seenheads.SeenHeadsProviderImplementation", "getMetadataProvider");
                                        arrayListA0u.add(this.A03.A00());
                                        C18P.A18(c1ye);
                                    }
                                    if (A04()) {
                                        C18O.A1C(c1ye, atomicIntegerA15);
                                        arrayListA0u.add(this.A04.A00());
                                        C18P.A18(c1ye);
                                    }
                                    if (A05()) {
                                        C18O.A1G(c1ye, atomicIntegerA15);
                                        arrayListA0u.add(this.A05.A00());
                                        C18P.A18(c1ye);
                                    }
                                    if (A06()) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.threadlist.core.threadmetadata.unread.UnreadMessageImplementation", "getMetadataProvider");
                                        C2V6 c2v6 = (C2V6) this.A06.A00.A00.get();
                                        if (c2v6 == null) {
                                            C24750yX.A0K(c2v6, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadlist.thread.syncprotocol.metadataprovider.ThreadMetadataProvider<out com.facebook.xapp.messaging.threadlist.thread.row.model.api.ThreadMetadata>");
                                            throw C0RU.createAndThrow();
                                        }
                                        arrayListA0u.add(c2v6);
                                    }
                                    while (arrayListA0u.size() < A00()) {
                                        arrayListA0u.add(null);
                                    }
                                    return arrayListA0u;
                                } finally {
                                    C18P.A18(c1ye);
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            default:
                throw C18P.A0h(str);
        }
        this.A00 = c4kf;
    }
}
