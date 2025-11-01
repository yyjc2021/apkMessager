package com.facebook.messaging.reactions;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Transformations;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.reactions.plugins.reactions.reactionsreactorsv1datahandler.ReactionsReactorsV1DataHandlerImplementation;
import com.facebook.messaging.reactions.plugins.reactions.reactionsreactorsv2datahandler.ReactionsReactorsV2DataHandlerImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionCount;
import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionsCount;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.LinkedListMultimap;
import com.google.common.collect.RegularImmutableMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165597oP;
import p000X.AbstractC165637oT;
import p000X.AbstractC22351AkC;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC56224RyX;
import p000X.AbstractC89334Eq;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C113245Sz;
import p000X.C177528Vl;
import p000X.C177538Vm;
import p000X.C179038bH;
import p000X.C186188pa;
import p000X.C18960nH;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1C4;
import p000X.C1C7;
import p000X.C1CP;
import p000X.C1Y5;
import p000X.C1YE;
import p000X.C21830Ab5;
import p000X.C22369AkV;
import p000X.C22410AlA;
import p000X.C23061AwO;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C29931Lm;
import p000X.C2NJ;
import p000X.C2TH;
import p000X.C31975Ewf;
import p000X.C37556Hsp;
import p000X.C45040LLi;
import p000X.C46268LvK;
import p000X.C48332Ba;
import p000X.C4G6;
import p000X.C4IH;
import p000X.C52480Po4;
import p000X.C56255Rz7;
import p000X.C57331SlV;
import p000X.C57335SlZ;
import p000X.C58397TCz;
import p000X.C58975Tg2;
import p000X.C58977Tg4;
import p000X.C59751Twm;
import p000X.C59815Ty7;
import p000X.C59816Ty8;
import p000X.C5Rs;
import p000X.C5T5;
import p000X.C79113lz;
import p000X.C8VI;
import p000X.C8VR;
import p000X.C93784aG;
import p000X.C93814aK;
import p000X.CO7;
import p000X.DBP;
import p000X.DialogInterfaceOnClickListenerC34448GTb;
import p000X.E9N;
import p000X.EnumC28011By;
import p000X.G5K;
import p000X.GFV;
import p000X.InterfaceExecutorC879147r;
import p000X.L7P;
import p000X.MY7;
import p000X.N6T;
import p000X.S0X;
import p000X.TA7;
import p000X.TLQ;
import p000X.TWU;
import p000X.TWV;
import p000X.TXt;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public class M4MessageReactionsReactorsFragment extends AbstractMessageReactionsReactorsFragment {
    public int A01;
    public FrameLayout A02;
    public FbUserSession A04;
    public C93814aK A05;
    public C0M4 A06;
    public C0M4 A07;
    public LithoView A08;
    public Message A09;
    public ThreadCustomization A0A;
    public ThreadSummary A0B;
    public C31975Ewf A0C;
    public G5K A0D;
    public GFV A0E;
    public C57331SlV A0F;
    public C57335SlZ A0G;
    public Capabilities A0I;
    public MessageReactionsCount A0J;
    public ThreadThemeInfo A0K;
    public Integer A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public C0M4 A0Q;
    public C179038bH A0R;
    public final C0M4 A0X = new C271918d(this, 131404);
    public final C0M4 A0U = C271818c.A00(67835);
    public final C0M4 A0Y = C271818c.A00(67853);
    public final C0M4 A0S = C271818c.A00(68618);
    public final C0M4 A0T = C271918d.A00(66265);
    public final C0M4 A0Z = C271918d.A00(65538);
    public final C58977Tg4 A0V = new C58977Tg4(this);
    public int A00 = 0;
    public final Map A0W = AnonymousClass001.A0w();
    public AbstractC89334Eq A03 = new C37556Hsp(new C59815Ty7(15));
    public MigColorScheme A0H = LightColorScheme.A00();

    private int A06(String str) {
        ImmutableList immutableListA01;
        C57331SlV c57331SlV = this.A0F;
        if (c57331SlV != null && (immutableListA01 = c57331SlV.A01()) != null && !immutableListA01.isEmpty()) {
            Iterator<E> it = immutableListA01.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (AnonymousClass001.A0h(it).equals(str)) {
                    return this.A0N ? i : i + 1;
                }
                i++;
            }
        }
        return 0;
    }

    public static void A08(EnumC28011By enumC28011By, ThreadKey threadKey, M4MessageReactionsReactorsFragment m4MessageReactionsReactorsFragment, User user) {
        C8VI c8vi = (C8VI) AbstractC272018e.A07(m4MessageReactionsReactorsFragment.requireContext(), 65790);
        ContextualProfileLoggingData contextualProfileLoggingData = new ContextualProfileLoggingData(null, RegularImmutableMap.A03, AbstractC22351AkC.A00(135), "", false);
        c8vi.A02(m4MessageReactionsReactorsFragment.requireContext(), m4MessageReactionsReactorsFragment.getParentFragmentManager(), m4MessageReactionsReactorsFragment.A04, enumC28011By, threadKey, user, null, contextualProfileLoggingData);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x021c A[Catch: Exception -> 0x0285, all -> 0x0287, TryCatch #8 {Exception -> 0x0285, blocks: (B:87:0x0185, B:88:0x019d, B:90:0x01a3, B:93:0x01c3, B:95:0x01e2, B:96:0x01f1, B:98:0x020e, B:104:0x0220, B:105:0x0222, B:107:0x022e, B:108:0x0242, B:102:0x021c, B:109:0x024b, B:111:0x0251, B:112:0x0260, B:114:0x026f, B:115:0x027b), top: B:154:0x0185, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0242 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x022e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:177:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0089 A[Catch: all -> 0x030c, TRY_LEAVE, TryCatch #10 {all -> 0x030c, blocks: (B:32:0x0083, B:34:0x0089, B:46:0x00e0, B:80:0x016e, B:82:0x0174, B:83:0x0177, B:84:0x017c, B:86:0x0182, B:119:0x0288, B:120:0x028b, B:50:0x00e7, B:42:0x00c7, B:44:0x00cd, B:35:0x008c, B:37:0x009e, B:38:0x00ab, B:40:0x00b1, B:41:0x00c0, B:48:0x00e5, B:45:0x00d0, B:87:0x0185, B:88:0x019d, B:90:0x01a3, B:93:0x01c3, B:95:0x01e2, B:96:0x01f1, B:98:0x020e, B:104:0x0220, B:105:0x0222, B:107:0x022e, B:108:0x0242, B:102:0x021c, B:109:0x024b, B:111:0x0251, B:112:0x0260, B:114:0x026f, B:115:0x027b, B:117:0x0286), top: B:159:0x0083, inners: #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c7 A[Catch: all -> 0x030c, TRY_ENTER, TryCatch #10 {all -> 0x030c, blocks: (B:32:0x0083, B:34:0x0089, B:46:0x00e0, B:80:0x016e, B:82:0x0174, B:83:0x0177, B:84:0x017c, B:86:0x0182, B:119:0x0288, B:120:0x028b, B:50:0x00e7, B:42:0x00c7, B:44:0x00cd, B:35:0x008c, B:37:0x009e, B:38:0x00ab, B:40:0x00b1, B:41:0x00c0, B:48:0x00e5, B:45:0x00d0, B:87:0x0185, B:88:0x019d, B:90:0x01a3, B:93:0x01c3, B:95:0x01e2, B:96:0x01f1, B:98:0x020e, B:104:0x0220, B:105:0x0222, B:107:0x022e, B:108:0x0242, B:102:0x021c, B:109:0x024b, B:111:0x0251, B:112:0x0260, B:114:0x026f, B:115:0x027b, B:117:0x0286), top: B:159:0x0083, inners: #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0107 A[Catch: all -> 0x0311, TryCatch #1 {all -> 0x0311, blocks: (B:19:0x0048, B:21:0x004e, B:30:0x0069, B:52:0x0101, B:54:0x0107, B:55:0x010a, B:65:0x0133, B:67:0x0139, B:68:0x013c, B:69:0x0140, B:71:0x0146, B:76:0x0153, B:78:0x015a, B:56:0x010e, B:58:0x0114, B:77:0x0157, B:26:0x005b, B:27:0x0060, B:29:0x0066, B:72:0x0149, B:74:0x0151, B:22:0x0051, B:24:0x0059, B:59:0x0117, B:61:0x011d), top: B:149:0x0048, inners: #2, #7, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x010e A[Catch: all -> 0x0311, TryCatch #1 {all -> 0x0311, blocks: (B:19:0x0048, B:21:0x004e, B:30:0x0069, B:52:0x0101, B:54:0x0107, B:55:0x010a, B:65:0x0133, B:67:0x0139, B:68:0x013c, B:69:0x0140, B:71:0x0146, B:76:0x0153, B:78:0x015a, B:56:0x010e, B:58:0x0114, B:77:0x0157, B:26:0x005b, B:27:0x0060, B:29:0x0066, B:72:0x0149, B:74:0x0151, B:22:0x0051, B:24:0x0059, B:59:0x0117, B:61:0x011d), top: B:149:0x0048, inners: #2, #7, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0139 A[Catch: all -> 0x0311, TryCatch #1 {all -> 0x0311, blocks: (B:19:0x0048, B:21:0x004e, B:30:0x0069, B:52:0x0101, B:54:0x0107, B:55:0x010a, B:65:0x0133, B:67:0x0139, B:68:0x013c, B:69:0x0140, B:71:0x0146, B:76:0x0153, B:78:0x015a, B:56:0x010e, B:58:0x0114, B:77:0x0157, B:26:0x005b, B:27:0x0060, B:29:0x0066, B:72:0x0149, B:74:0x0151, B:22:0x0051, B:24:0x0059, B:59:0x0117, B:61:0x011d), top: B:149:0x0048, inners: #2, #7, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0140 A[Catch: all -> 0x0311, TryCatch #1 {all -> 0x0311, blocks: (B:19:0x0048, B:21:0x004e, B:30:0x0069, B:52:0x0101, B:54:0x0107, B:55:0x010a, B:65:0x0133, B:67:0x0139, B:68:0x013c, B:69:0x0140, B:71:0x0146, B:76:0x0153, B:78:0x015a, B:56:0x010e, B:58:0x0114, B:77:0x0157, B:26:0x005b, B:27:0x0060, B:29:0x0066, B:72:0x0149, B:74:0x0151, B:22:0x0051, B:24:0x0059, B:59:0x0117, B:61:0x011d), top: B:149:0x0048, inners: #2, #7, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0174 A[Catch: all -> 0x030c, TryCatch #10 {all -> 0x030c, blocks: (B:32:0x0083, B:34:0x0089, B:46:0x00e0, B:80:0x016e, B:82:0x0174, B:83:0x0177, B:84:0x017c, B:86:0x0182, B:119:0x0288, B:120:0x028b, B:50:0x00e7, B:42:0x00c7, B:44:0x00cd, B:35:0x008c, B:37:0x009e, B:38:0x00ab, B:40:0x00b1, B:41:0x00c0, B:48:0x00e5, B:45:0x00d0, B:87:0x0185, B:88:0x019d, B:90:0x01a3, B:93:0x01c3, B:95:0x01e2, B:96:0x01f1, B:98:0x020e, B:104:0x0220, B:105:0x0222, B:107:0x022e, B:108:0x0242, B:102:0x021c, B:109:0x024b, B:111:0x0251, B:112:0x0260, B:114:0x026f, B:115:0x027b, B:117:0x0286), top: B:159:0x0083, inners: #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x017c A[Catch: all -> 0x030c, TryCatch #10 {all -> 0x030c, blocks: (B:32:0x0083, B:34:0x0089, B:46:0x00e0, B:80:0x016e, B:82:0x0174, B:83:0x0177, B:84:0x017c, B:86:0x0182, B:119:0x0288, B:120:0x028b, B:50:0x00e7, B:42:0x00c7, B:44:0x00cd, B:35:0x008c, B:37:0x009e, B:38:0x00ab, B:40:0x00b1, B:41:0x00c0, B:48:0x00e5, B:45:0x00d0, B:87:0x0185, B:88:0x019d, B:90:0x01a3, B:93:0x01c3, B:95:0x01e2, B:96:0x01f1, B:98:0x020e, B:104:0x0220, B:105:0x0222, B:107:0x022e, B:108:0x0242, B:102:0x021c, B:109:0x024b, B:111:0x0251, B:112:0x0260, B:114:0x026f, B:115:0x027b, B:117:0x0286), top: B:159:0x0083, inners: #4, #5 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A09(M4MessageReactionsReactorsFragment m4MessageReactionsReactorsFragment) {
        C179038bH c179038bH;
        boolean z;
        TLQ tlq;
        C1YE c1ye;
        TLQ tlq2;
        TLQ tlq3;
        TLQ tlq4;
        C58397TCz c58397TCzA00;
        C177528Vl c177528Vl;
        Message message = m4MessageReactionsReactorsFragment.A09;
        AnonymousClass066.A00(message);
        ThreadKey threadKey = message.A0V;
        if (m4MessageReactionsReactorsFragment.A0F == null || threadKey == null || (c179038bH = m4MessageReactionsReactorsFragment.A0R) == null || m4MessageReactionsReactorsFragment.A0I == null) {
            return;
        }
        boolean z2 = m4MessageReactionsReactorsFragment.A0M;
        FbUserSession fbUserSession = m4MessageReactionsReactorsFragment.A04;
        Message message2 = m4MessageReactionsReactorsFragment.A09;
        C4G6 c4g6A00 = z2 ? c179038bH.A00(message2) : c179038bH.A01(fbUserSession, message2);
        C57331SlV c57331SlV = m4MessageReactionsReactorsFragment.A0F;
        if (!m4MessageReactionsReactorsFragment.A0O) {
            z = m4MessageReactionsReactorsFragment.A0M;
        }
        TLQ tlq5 = c57331SlV.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye2 = tlq5.A06;
        c1ye2.A05("messaging.reactions.datahandlers.ReactionsReactorsDataHandlerInterfaceSpec", "setViewerRemovedReaction");
        try {
        } catch (Throwable th) {
            c1ye2.A00();
            throw th;
        }
        try {
            try {
                try {
                    if (TLQ.A01(tlq5)) {
                        AbstractC56224RyX.A1B(c1ye2, "setViewerRemovedReaction", atomicIntegerA15);
                        try {
                            try {
                                tlq5.A0A.A02.A03 = z;
                            } catch (Exception e) {
                                throw e;
                            }
                        } finally {
                        }
                    } else {
                        if (TLQ.A00(tlq5)) {
                            AbstractC56224RyX.A0z(c1ye2, "setViewerRemovedReaction", atomicIntegerA15);
                        }
                        c1ye2.A00();
                        C57331SlV c57331SlV2 = m4MessageReactionsReactorsFragment.A0F;
                        MessageReactionsCount messageReactionsCount = m4MessageReactionsReactorsFragment.A0J;
                        Capabilities capabilities = m4MessageReactionsReactorsFragment.A0I;
                        tlq = c57331SlV2.A00.A00;
                        atomicIntegerA15.getAndIncrement();
                        c1ye2 = tlq.A06;
                        c1ye2.A05("messaging.reactions.datahandlers.ReactionsReactorsDataHandlerInterfaceSpec", "setReactionsDataHandler");
                        if (TLQ.A01(tlq)) {
                            if (TLQ.A00(tlq)) {
                                AbstractC56224RyX.A0z(c1ye2, "setReactionsDataHandler", atomicIntegerA15);
                                ReactionsReactorsV1DataHandlerImplementation reactionsReactorsV1DataHandlerImplementation = tlq.A09;
                                C24750yX.A0G(capabilities, 1);
                                reactionsReactorsV1DataHandlerImplementation.A04.A00 = new C177528Vl(reactionsReactorsV1DataHandlerImplementation.A03, capabilities, messageReactionsCount, c4g6A00);
                            }
                            c1ye2.A00();
                            C57331SlV c57331SlV3 = m4MessageReactionsReactorsFragment.A0F;
                            ThreadCustomization threadCustomization = m4MessageReactionsReactorsFragment.A0A;
                            tlq2 = c57331SlV3.A00.A00;
                            atomicIntegerA15.getAndIncrement();
                            c1ye2 = tlq2.A06;
                            c1ye2.A05("messaging.reactions.datahandlers.ReactionsReactorsDataHandlerInterfaceSpec", "setThreadCustomizationData");
                            if (!TLQ.A01(tlq2)) {
                                if (TLQ.A00(tlq2)) {
                                    AbstractC56224RyX.A0z(c1ye2, "setThreadCustomizationData", atomicIntegerA15);
                                    try {
                                        try {
                                            tlq2.A09.A02 = threadCustomization;
                                        } catch (Throwable th2) {
                                            C18P.A18(c1ye2);
                                            throw th2;
                                        }
                                    } catch (Exception e2) {
                                        throw e2;
                                    }
                                } else {
                                    c1ye2.A00();
                                    tlq3 = m4MessageReactionsReactorsFragment.A0F.A00.A00;
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye2 = tlq3.A06;
                                    c1ye2.A05("messaging.reactions.datahandlers.ReactionsReactorsDataHandlerInterfaceSpec", "setReactionsToUserKeysMultimap");
                                    if (TLQ.A01(tlq3)) {
                                        if (TLQ.A00(tlq3)) {
                                            AbstractC56224RyX.A0z(c1ye2, "setReactionsToUserKeysMultimap", atomicIntegerA15);
                                            try {
                                                try {
                                                    tlq3.A09.A04.A02 = c4g6A00;
                                                } finally {
                                                }
                                            } catch (Exception e3) {
                                                throw e3;
                                            }
                                        }
                                        c1ye2.A00();
                                        tlq4 = m4MessageReactionsReactorsFragment.A0F.A00.A00;
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye2 = tlq4.A06;
                                        c1ye2.A05("messaging.reactions.datahandlers.ReactionsReactorsDataHandlerInterfaceSpec", "load");
                                        if (!TLQ.A01(tlq4)) {
                                            if (TLQ.A00(tlq4)) {
                                                AbstractC56224RyX.A0z(c1ye2, "load", atomicIntegerA15);
                                                try {
                                                    try {
                                                        ReactionsReactorsV1DataHandlerImplementation reactionsReactorsV1DataHandlerImplementation2 = tlq4.A09;
                                                        FbUserSession fbUserSession2 = reactionsReactorsV1DataHandlerImplementation2.A01;
                                                        C4G6 c4g6 = reactionsReactorsV1DataHandlerImplementation2.A04.A02;
                                                        ArrayListMultimap arrayListMultimap = new ArrayListMultimap();
                                                        ThreadCustomization threadCustomization2 = reactionsReactorsV1DataHandlerImplementation2.A02;
                                                        int i = 0;
                                                        for (Object obj : c4g6.AS3()) {
                                                            C24750yX.A0C(obj);
                                                            Map.Entry entry = (Map.Entry) obj;
                                                            User userA00 = ((C48332Ba) AbstractC29061Hl.A06(fbUserSession2, 65744)).A00((UserKey) entry.getValue());
                                                            if (userA00 != null) {
                                                                if (threadCustomization2 != null) {
                                                                    C79113lz c79113lz = new C79113lz();
                                                                    c79113lz.A0A = (UserKey) entry.getValue();
                                                                    String strA0D = ((C2NJ) AbstractC29061Hl.A06(fbUserSession2, 16774)).A0D(c79113lz.A00(), threadCustomization2);
                                                                    if (strA0D != null) {
                                                                        C1CP c1cp = new C1CP();
                                                                        c1cp.A02(userA00);
                                                                        c1cp.A1H = strA0D;
                                                                        userA00 = new User(c1cp);
                                                                    }
                                                                }
                                                                C57335SlZ c57335SlZ = new C57335SlZ();
                                                                c57335SlZ.A02 = new String();
                                                                c57335SlZ.A03 = new String();
                                                                c57335SlZ.A00 = userA00;
                                                                c57335SlZ.A03 = c57335SlZ.A01();
                                                                if (userA00 != null) {
                                                                    String str = userA00.A1O;
                                                                    String strA00 = userA00.A0a.A00();
                                                                    if (str == null) {
                                                                        if (strA00 != null) {
                                                                            str = strA00;
                                                                        } else {
                                                                            str = c57335SlZ.A02;
                                                                            if (str != null) {
                                                                            }
                                                                            if (C24750yX.areEqual(c57335SlZ.A01(), reactionsReactorsV1DataHandlerImplementation2.A07)) {
                                                                                arrayListMultimap.Cjv(entry.getKey(), c57335SlZ);
                                                                            } else {
                                                                                LinkedListMultimap linkedListMultimap = new LinkedListMultimap(arrayListMultimap);
                                                                                arrayListMultimap.clear();
                                                                                arrayListMultimap.Cjv(entry.getKey(), c57335SlZ);
                                                                                arrayListMultimap.Cjy(linkedListMultimap);
                                                                            }
                                                                        }
                                                                    }
                                                                    c57335SlZ.A02 = str;
                                                                    if (C24750yX.areEqual(c57335SlZ.A01(), reactionsReactorsV1DataHandlerImplementation2.A07)) {
                                                                    }
                                                                }
                                                            } else {
                                                                i++;
                                                            }
                                                        }
                                                        if (i > 0) {
                                                            C18960nH.A0P("ReactionsReactorsV1DataHandler", "Missing %d reactors from user cache.", Integer.valueOf(i));
                                                        }
                                                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                                                        arrayListA0t.addAll(c4g6.keySet());
                                                        if (!reactionsReactorsV1DataHandlerImplementation2.A08) {
                                                            C59751Twm c59751Twm = new C59751Twm();
                                                            c59751Twm.A00 = c4g6;
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            Collections.sort(arrayListA0t, c59751Twm);
                                                        }
                                                        reactionsReactorsV1DataHandlerImplementation2.A05 = ImmutableList.copyOf((Collection) arrayListA0t);
                                                        reactionsReactorsV1DataHandlerImplementation2.A06 = arrayListMultimap;
                                                    } catch (Exception e4) {
                                                        throw e4;
                                                    }
                                                } catch (Throwable th3) {
                                                    C18P.A18(c1ye2);
                                                    throw th3;
                                                }
                                            }
                                            c1ye2.A00();
                                            A0B(m4MessageReactionsReactorsFragment);
                                            c58397TCzA00 = m4MessageReactionsReactorsFragment.A0F.A00();
                                            if (c58397TCzA00 != null || (c177528Vl = c58397TCzA00.A00) == null) {
                                                return;
                                            }
                                            if (m4MessageReactionsReactorsFragment.A00 > 1 && c177528Vl.Bmt() == 0 && C2TH.A07(m4MessageReactionsReactorsFragment.A0B)) {
                                                AnonymousClass066.A00(m4MessageReactionsReactorsFragment.A04);
                                                C22369AkV.A02(CO7.A0S, Long.valueOf(threadKey.A04), 138, 80, 3);
                                            }
                                            m4MessageReactionsReactorsFragment.A00 = m4MessageReactionsReactorsFragment.A0N ? 0 : c177528Vl.Bmt();
                                            C0M4 c0m4 = m4MessageReactionsReactorsFragment.A0T;
                                            String str2 = ((User) c0m4.get()).A1O;
                                            String strA002 = ((User) c0m4.get()).A0a.A00();
                                            if (str2 == null) {
                                                str2 = strA002;
                                            }
                                            String str3 = ((User) c0m4.get()).A17;
                                            C24750yX.A0H(str2, 1, str3);
                                            C57335SlZ c57335SlZ2 = new C57335SlZ();
                                            c57335SlZ2.A02 = new String();
                                            c57335SlZ2.A02 = str2;
                                            c57335SlZ2.A03 = str3;
                                            c57335SlZ2.A01 = UserKey.A01(str3);
                                            m4MessageReactionsReactorsFragment.A0G = c57335SlZ2;
                                            return;
                                        }
                                        AbstractC56224RyX.A1B(c1ye2, "load", atomicIntegerA15);
                                        c1ye2.A00();
                                        A0B(m4MessageReactionsReactorsFragment);
                                        c58397TCzA00 = m4MessageReactionsReactorsFragment.A0F.A00();
                                        if (c58397TCzA00 != null) {
                                            return;
                                        } else {
                                            return;
                                        }
                                    }
                                    AbstractC56224RyX.A1B(c1ye2, "setReactionsToUserKeysMultimap", atomicIntegerA15);
                                    c1ye2.A00();
                                    tlq4 = m4MessageReactionsReactorsFragment.A0F.A00.A00;
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye2 = tlq4.A06;
                                    c1ye2.A05("messaging.reactions.datahandlers.ReactionsReactorsDataHandlerInterfaceSpec", "load");
                                    if (!TLQ.A01(tlq4)) {
                                    }
                                    c1ye2.A00();
                                    A0B(m4MessageReactionsReactorsFragment);
                                    c58397TCzA00 = m4MessageReactionsReactorsFragment.A0F.A00();
                                    if (c58397TCzA00 != null) {
                                    }
                                }
                                c1ye2.A00();
                                throw th;
                            }
                            AbstractC56224RyX.A1B(c1ye2, "setThreadCustomizationData", atomicIntegerA15);
                            c1ye2.A00();
                            tlq3 = m4MessageReactionsReactorsFragment.A0F.A00.A00;
                            atomicIntegerA15.getAndIncrement();
                            c1ye2 = tlq3.A06;
                            c1ye2.A05("messaging.reactions.datahandlers.ReactionsReactorsDataHandlerInterfaceSpec", "setReactionsToUserKeysMultimap");
                            if (TLQ.A01(tlq3)) {
                            }
                            c1ye2.A00();
                            tlq4 = m4MessageReactionsReactorsFragment.A0F.A00.A00;
                            atomicIntegerA15.getAndIncrement();
                            c1ye2 = tlq4.A06;
                            c1ye2.A05("messaging.reactions.datahandlers.ReactionsReactorsDataHandlerInterfaceSpec", "load");
                            if (!TLQ.A01(tlq4)) {
                            }
                            c1ye2.A00();
                            A0B(m4MessageReactionsReactorsFragment);
                            c58397TCzA00 = m4MessageReactionsReactorsFragment.A0F.A00();
                            if (c58397TCzA00 != null) {
                            }
                        } else {
                            AbstractC56224RyX.A1B(c1ye2, "setReactionsDataHandler", atomicIntegerA15);
                            ReactionsReactorsV2DataHandlerImplementation reactionsReactorsV2DataHandlerImplementation = tlq.A0A;
                            C24750yX.A0G(capabilities, 1);
                            reactionsReactorsV2DataHandlerImplementation.A02.A00 = new C177528Vl(reactionsReactorsV2DataHandlerImplementation.A01, capabilities, messageReactionsCount, c4g6A00);
                            if (messageReactionsCount != null) {
                                ImmutableList immutableList = messageReactionsCount.A01;
                                C24750yX.A0C(immutableList);
                                ImmutableList.Builder builder = ImmutableList.builder();
                                Iterator<E> it = immutableList.iterator();
                                while (it.hasNext()) {
                                    String str4 = ((MessageReactionCount) it.next()).A02;
                                    C24750yX.A0C(str4);
                                    builder.add((Object) str4);
                                }
                                reactionsReactorsV2DataHandlerImplementation.A03 = C1C4.A01(builder);
                            }
                        }
                        c1ye2.A00();
                        C57331SlV c57331SlV32 = m4MessageReactionsReactorsFragment.A0F;
                        ThreadCustomization threadCustomization3 = m4MessageReactionsReactorsFragment.A0A;
                        tlq2 = c57331SlV32.A00.A00;
                        atomicIntegerA15.getAndIncrement();
                        c1ye2 = tlq2.A06;
                        c1ye2.A05("messaging.reactions.datahandlers.ReactionsReactorsDataHandlerInterfaceSpec", "setThreadCustomizationData");
                        if (!TLQ.A01(tlq2)) {
                        }
                        c1ye2.A00();
                        tlq3 = m4MessageReactionsReactorsFragment.A0F.A00.A00;
                        atomicIntegerA15.getAndIncrement();
                        c1ye2 = tlq3.A06;
                        c1ye2.A05("messaging.reactions.datahandlers.ReactionsReactorsDataHandlerInterfaceSpec", "setReactionsToUserKeysMultimap");
                        if (TLQ.A01(tlq3)) {
                        }
                        c1ye2.A00();
                        tlq4 = m4MessageReactionsReactorsFragment.A0F.A00.A00;
                        atomicIntegerA15.getAndIncrement();
                        c1ye2 = tlq4.A06;
                        c1ye2.A05("messaging.reactions.datahandlers.ReactionsReactorsDataHandlerInterfaceSpec", "load");
                        if (!TLQ.A01(tlq4)) {
                        }
                        c1ye2.A00();
                        A0B(m4MessageReactionsReactorsFragment);
                        c58397TCzA00 = m4MessageReactionsReactorsFragment.A0F.A00();
                        if (c58397TCzA00 != null) {
                        }
                    }
                    if (TLQ.A01(tlq)) {
                    }
                    c1ye2.A00();
                    C57331SlV c57331SlV322 = m4MessageReactionsReactorsFragment.A0F;
                    ThreadCustomization threadCustomization32 = m4MessageReactionsReactorsFragment.A0A;
                    tlq2 = c57331SlV322.A00.A00;
                    atomicIntegerA15.getAndIncrement();
                    c1ye2 = tlq2.A06;
                    c1ye2.A05("messaging.reactions.datahandlers.ReactionsReactorsDataHandlerInterfaceSpec", "setThreadCustomizationData");
                    if (!TLQ.A01(tlq2)) {
                    }
                    c1ye2.A00();
                    tlq3 = m4MessageReactionsReactorsFragment.A0F.A00.A00;
                    atomicIntegerA15.getAndIncrement();
                    c1ye2 = tlq3.A06;
                    c1ye2.A05("messaging.reactions.datahandlers.ReactionsReactorsDataHandlerInterfaceSpec", "setReactionsToUserKeysMultimap");
                    if (TLQ.A01(tlq3)) {
                    }
                    c1ye2.A00();
                    tlq4 = m4MessageReactionsReactorsFragment.A0F.A00.A00;
                    atomicIntegerA15.getAndIncrement();
                    c1ye2 = tlq4.A06;
                    c1ye2.A05("messaging.reactions.datahandlers.ReactionsReactorsDataHandlerInterfaceSpec", "load");
                    if (!TLQ.A01(tlq4)) {
                    }
                    c1ye2.A00();
                    A0B(m4MessageReactionsReactorsFragment);
                    c58397TCzA00 = m4MessageReactionsReactorsFragment.A0F.A00();
                    if (c58397TCzA00 != null) {
                    }
                } catch (Exception e5) {
                    throw e5;
                }
            } finally {
            }
        } catch (Throwable th4) {
            c1ye.A00();
            throw th4;
        }
        C18P.A18(c1ye2);
        c1ye2.A00();
        C57331SlV c57331SlV22 = m4MessageReactionsReactorsFragment.A0F;
        MessageReactionsCount messageReactionsCount2 = m4MessageReactionsReactorsFragment.A0J;
        Capabilities capabilities2 = m4MessageReactionsReactorsFragment.A0I;
        tlq = c57331SlV22.A00.A00;
        atomicIntegerA15.getAndIncrement();
        c1ye2 = tlq.A06;
        c1ye2.A05("messaging.reactions.datahandlers.ReactionsReactorsDataHandlerInterfaceSpec", "setReactionsDataHandler");
    }

    public static void A0A(M4MessageReactionsReactorsFragment m4MessageReactionsReactorsFragment) {
        if (C177538Vm.A00((C177538Vm) m4MessageReactionsReactorsFragment.A0U.get(), m4MessageReactionsReactorsFragment.A0B, m4MessageReactionsReactorsFragment.A0I)) {
            MailboxFeature mailboxFeature = (MailboxFeature) C1C7.A04(m4MessageReactionsReactorsFragment.A04, 99767);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
            if (interfaceExecutorC879147rARm.CtE(new L7P(mailboxFeature, mailboxFutureImpl, 19))) {
                return;
            }
            mailboxFutureImpl.cancel(false);
        }
    }

    public static void A0B(M4MessageReactionsReactorsFragment m4MessageReactionsReactorsFragment) {
        C57331SlV c57331SlV;
        ImmutableList immutableListA01;
        Capabilities capabilities = m4MessageReactionsReactorsFragment.A0I;
        if (capabilities == null || capabilities.A00(18) || m4MessageReactionsReactorsFragment.A01 == 0 || (c57331SlV = m4MessageReactionsReactorsFragment.A0F) == null || (immutableListA01 = c57331SlV.A01()) == null || immutableListA01.isEmpty()) {
            return;
        }
        int size = immutableListA01.size();
        int i = m4MessageReactionsReactorsFragment.A01;
        int i2 = i - 1;
        if (size > i2) {
            String str = (String) (m4MessageReactionsReactorsFragment.A0N ? immutableListA01.get(i) : immutableListA01.get(i2));
            if (m4MessageReactionsReactorsFragment.A0W.containsKey(str)) {
                return;
            }
            ((C46268LvK) C1C7.A04(m4MessageReactionsReactorsFragment.A04, 99767)).A00(null, str).addResultCallback(new S0X(m4MessageReactionsReactorsFragment, C272118f.A01(16398), str, 9));
        }
    }

    public static void A0C(M4MessageReactionsReactorsFragment m4MessageReactionsReactorsFragment, Capabilities capabilities, Integer num, String str) {
        Context context = m4MessageReactionsReactorsFragment.getContext();
        C0M4 c0m4 = m4MessageReactionsReactorsFragment.A0Q;
        AnonymousClass066.A00(c0m4);
        c0m4.get();
        C23061AwO c23061AwOA02 = C93784aG.A02(context, m4MessageReactionsReactorsFragment.A0H);
        c23061AwOA02.A0P(context.getString(2132025851));
        c23061AwOA02.A0J(" ");
        c23061AwOA02.A0H(new TWV(m4MessageReactionsReactorsFragment, 1));
        c23061AwOA02.A0G(new DialogInterfaceOnClickListenerC34448GTb(m4MessageReactionsReactorsFragment, capabilities, num, str, 2), context.getString(2132025850));
        c23061AwOA02.A0B(new TWU(m4MessageReactionsReactorsFragment, 4), 2132025847);
        c23061AwOA02.A06(new DBP(m4MessageReactionsReactorsFragment, 3));
        c23061AwOA02.A04();
        c23061AwOA02.A03();
        C93814aK c93814aK = m4MessageReactionsReactorsFragment.A05;
        if (c93814aK != null) {
            c93814aK.A02();
        }
        m4MessageReactionsReactorsFragment.A02.setAlpha(1.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0D(M4MessageReactionsReactorsFragment m4MessageReactionsReactorsFragment, Capabilities capabilities, Integer num, String str) {
        ThreadSummary threadSummary;
        ThreadKey threadKey;
        Message message = m4MessageReactionsReactorsFragment.A09;
        if (message == null || message.A0V == null || message.A1f == null || m4MessageReactionsReactorsFragment.A0E == null || m4MessageReactionsReactorsFragment.A0R == null) {
            return;
        }
        EnumC28011By enumC28011By = null;
        String str2 = null;
        if (num != null) {
            str2 = str;
        }
        MY7 my7 = (MY7) m4MessageReactionsReactorsFragment.A0X.get();
        FbUserSession fbUserSession = m4MessageReactionsReactorsFragment.A04;
        AnonymousClass066.A00(fbUserSession);
        Context context = m4MessageReactionsReactorsFragment.getContext();
        Message message2 = m4MessageReactionsReactorsFragment.A09;
        my7.A00(context, fbUserSession, message2.A0V, m4MessageReactionsReactorsFragment.A0B, capabilities, num, str2, message2.A1f, message2.A05);
        AnonymousClass066.A00(m4MessageReactionsReactorsFragment.A09);
        C0M4 c0m4 = m4MessageReactionsReactorsFragment.A07;
        AnonymousClass066.A00(c0m4);
        C8VR c8vr = (C8VR) c0m4.get();
        Message message3 = m4MessageReactionsReactorsFragment.A09;
        ParticipantInfo participantInfo = message3.A0L;
        c8vr.A01(message3, m4MessageReactionsReactorsFragment.A0L, "tap_to_remove", "reaction", str, str2, participantInfo == null ? null : participantInfo.A0G.f3830id);
        A09(m4MessageReactionsReactorsFragment);
        C57331SlV c57331SlV = m4MessageReactionsReactorsFragment.A0F;
        if (c57331SlV == null || m4MessageReactionsReactorsFragment.A08 == null) {
            return;
        }
        C58397TCz c58397TCzA00 = c57331SlV.A00();
        ImmutableList immutableListA01 = m4MessageReactionsReactorsFragment.A0F.A01();
        if (c58397TCzA00 == null || immutableListA01 == null) {
            return;
        }
        C4G6 c4g6 = c58397TCzA00.A02;
        if (immutableListA01.isEmpty() || c4g6.isEmpty()) {
            A0A(m4MessageReactionsReactorsFragment);
            m4MessageReactionsReactorsFragment.A0z();
            return;
        }
        boolean z = false;
        if (!A0E(m4MessageReactionsReactorsFragment) || num != C0RG.A0C || ((immutableListA01.contains(str) && c4g6.containsKey(str)) || (m4MessageReactionsReactorsFragment.A01 == 0 && !m4MessageReactionsReactorsFragment.A0N))) {
            if (m4MessageReactionsReactorsFragment.A01 != 0) {
                if (str2 != null) {
                    m4MessageReactionsReactorsFragment.A01 = m4MessageReactionsReactorsFragment.A06(str2);
                } else {
                    if (!immutableListA01.contains(str) || !c4g6.containsKey(str)) {
                        m4MessageReactionsReactorsFragment.A01 = 0;
                    }
                    z = true;
                }
            }
            m4MessageReactionsReactorsFragment.A0M = z;
            m4MessageReactionsReactorsFragment.A08.A0y();
            if (m4MessageReactionsReactorsFragment.A0F != null && m4MessageReactionsReactorsFragment.A0G != null) {
                FbUserSession fbUserSession2 = m4MessageReactionsReactorsFragment.A04;
                AnonymousClass066.A00(fbUserSession2);
                G5K g5kA00 = GFV.A00(m4MessageReactionsReactorsFragment.requireContext(), fbUserSession2, c58397TCzA00, immutableListA01, m4MessageReactionsReactorsFragment.A0G.A01(), m4MessageReactionsReactorsFragment.A0O);
                m4MessageReactionsReactorsFragment.A0D = g5kA00;
                FbUserSession fbUserSession3 = m4MessageReactionsReactorsFragment.A04;
                C58975Tg2 c58975Tg2 = new C58975Tg2(m4MessageReactionsReactorsFragment, capabilities);
                MigColorScheme migColorScheme = m4MessageReactionsReactorsFragment.A0H;
                boolean z2 = m4MessageReactionsReactorsFragment.A0N;
                AbstractC89334Eq abstractC89334Eq = m4MessageReactionsReactorsFragment.A03;
                int i = m4MessageReactionsReactorsFragment.A01;
                ThreadThemeInfo threadThemeInfo = m4MessageReactionsReactorsFragment.A0K;
                ImmutableList immutableList = threadThemeInfo == null ? threadThemeInfo.A0e : null;
                threadSummary = m4MessageReactionsReactorsFragment.A0B;
                if (threadSummary == null) {
                    threadKey = threadSummary.A0i;
                    enumC28011By = threadSummary.A0c;
                } else {
                    threadKey = null;
                }
                AbstractC165637oT.A11(1, fbUserSession3, g5kA00, migColorScheme);
                C31975Ewf c31975Ewf = new C31975Ewf();
                c31975Ewf.A02 = fbUserSession3;
                c31975Ewf.A06 = g5kA00;
                c31975Ewf.A05 = c58975Tg2;
                c31975Ewf.A07 = migColorScheme;
                c31975Ewf.A09 = z2;
                c31975Ewf.A01 = abstractC89334Eq;
                c31975Ewf.A00 = i;
                c31975Ewf.A08 = immutableList;
                c31975Ewf.A04 = threadKey;
                c31975Ewf.A03 = enumC28011By;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                m4MessageReactionsReactorsFragment.A0C = c31975Ewf;
            }
            m4MessageReactionsReactorsFragment.A08.A11(m4MessageReactionsReactorsFragment.A0C);
        }
        m4MessageReactionsReactorsFragment.A0z();
        if (str2 == null) {
            z = true;
        }
        m4MessageReactionsReactorsFragment.A0M = z;
        m4MessageReactionsReactorsFragment.A08.A0y();
        if (m4MessageReactionsReactorsFragment.A0F != null) {
            FbUserSession fbUserSession22 = m4MessageReactionsReactorsFragment.A04;
            AnonymousClass066.A00(fbUserSession22);
            G5K g5kA002 = GFV.A00(m4MessageReactionsReactorsFragment.requireContext(), fbUserSession22, c58397TCzA00, immutableListA01, m4MessageReactionsReactorsFragment.A0G.A01(), m4MessageReactionsReactorsFragment.A0O);
            m4MessageReactionsReactorsFragment.A0D = g5kA002;
            FbUserSession fbUserSession32 = m4MessageReactionsReactorsFragment.A04;
            C58975Tg2 c58975Tg22 = new C58975Tg2(m4MessageReactionsReactorsFragment, capabilities);
            MigColorScheme migColorScheme2 = m4MessageReactionsReactorsFragment.A0H;
            boolean z22 = m4MessageReactionsReactorsFragment.A0N;
            AbstractC89334Eq abstractC89334Eq2 = m4MessageReactionsReactorsFragment.A03;
            int i2 = m4MessageReactionsReactorsFragment.A01;
            ThreadThemeInfo threadThemeInfo2 = m4MessageReactionsReactorsFragment.A0K;
            if (threadThemeInfo2 == null) {
            }
            threadSummary = m4MessageReactionsReactorsFragment.A0B;
            if (threadSummary == null) {
            }
            AbstractC165637oT.A11(1, fbUserSession32, g5kA002, migColorScheme2);
            C31975Ewf c31975Ewf2 = new C31975Ewf();
            c31975Ewf2.A02 = fbUserSession32;
            c31975Ewf2.A06 = g5kA002;
            c31975Ewf2.A05 = c58975Tg22;
            c31975Ewf2.A07 = migColorScheme2;
            c31975Ewf2.A09 = z22;
            c31975Ewf2.A01 = abstractC89334Eq2;
            c31975Ewf2.A00 = i2;
            c31975Ewf2.A08 = immutableList;
            c31975Ewf2.A04 = threadKey;
            c31975Ewf2.A03 = enumC28011By;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            m4MessageReactionsReactorsFragment.A0C = c31975Ewf2;
        }
        m4MessageReactionsReactorsFragment.A08.A11(m4MessageReactionsReactorsFragment.A0C);
    }

    public static boolean A0E(M4MessageReactionsReactorsFragment m4MessageReactionsReactorsFragment) {
        if (m4MessageReactionsReactorsFragment.A0B == null) {
            return false;
        }
        m4MessageReactionsReactorsFragment.A0Y.get();
        Message message = m4MessageReactionsReactorsFragment.A09;
        AnonymousClass066.A00(message);
        ThreadKey threadKey = message.A0V;
        Capabilities capabilities = m4MessageReactionsReactorsFragment.A0I;
        ThreadSummary threadSummary = m4MessageReactionsReactorsFragment.A0B;
        return C113245Sz.A00(threadSummary.A0U, threadKey, capabilities, Boolean.valueOf(threadSummary.A2W));
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x022f  */
    @Override // com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) {
        int i;
        int iA02 = C0DX.A02(-1159957032);
        super.onCreate(bundle);
        this.A04 = C18O.A0C().A05(this);
        this.A0E = (GFV) AbstractC272018e.A05(100688);
        this.A0Q = C271918d.A00(68401);
        this.A0R = (C179038bH) C1C7.A04(this.A04, 115225);
        FbUserSession fbUserSession = this.A04;
        this.A06 = new C29931Lm(fbUserSession, 100165);
        this.A07 = new C29931Lm(fbUserSession, 163904);
        A0q(2, C01942._name_removed__res_0x7f1f04f0);
        String strA00 = C18M.A00(36);
        boolean z = false;
        if (bundle != null) {
            this.A01 = bundle.getInt(AbstractC22351AkC.A00(191));
            this.A0K = (ThreadThemeInfo) bundle.getParcelable("thread_theme_info_key");
            this.A0M = bundle.getBoolean("has_user_removed_reaction");
            this.A0A = (ThreadCustomization) bundle.getParcelable("thread_customization");
            this.A0B = (ThreadSummary) bundle.getParcelable(strA00);
        } else {
            this.A01 = 0;
        }
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null) {
            i = -302215209;
        } else {
            Parcelable parcelable = bundle2.getParcelable("message_key");
            AnonymousClass066.A00(parcelable);
            this.A09 = (Message) parcelable;
            this.A0B = (ThreadSummary) this.mArguments.getParcelable(strA00);
            C4IH c4ih = (C4IH) C272118f.A01(67605);
            ThreadSummary threadSummary = this.A0B;
            if (threadSummary != null && c4ih.A03(C5T5.A02(threadSummary))) {
                z = true;
            }
            this.A0O = z;
            if (this.A09.A1f == null || this.A0R == null) {
                i = 1224810458;
            } else {
                Bundle bundle3 = this.mArguments;
                String strA002 = C18M.A00(451);
                this.A0L = bundle3.containsKey(strA002) ? null : Integer.valueOf(this.mArguments.getInt(strA002));
                this.A0H = this.mArguments.getParcelable("color_scheme") != null ? (MigColorScheme) this.mArguments.getParcelable("color_scheme") : LightColorScheme.A00();
                this.A0I = (Capabilities) this.mArguments.getParcelable(AbstractC93724aA.A00(476));
                this.A0N = this.mArguments.getBoolean(AbstractC93724aA.A00(362));
                this.A0P = this.mArguments.getBoolean(AbstractC93724aA.A00(462));
                String string = this.mArguments.getString(AbstractC165597oP.A00(699));
                Context context = getContext();
                FbUserSession fbUserSession2 = this.A04;
                ThreadKey threadKey = this.A09.A0V;
                ThreadSummary threadSummary2 = this.A0B;
                Capabilities capabilities = this.A0I;
                AnonymousClass066.A00(capabilities);
                TA7 ta7 = (TA7) C1Y5.A00("com_facebook_messaging_reactions_plugins_interfaces_datahandlers_ReactionsReactorsDataHandlerInterfaceSpec", "All", new Object[]{context, fbUserSession2, threadKey, threadSummary2, capabilities, new C58397TCz(), this.A0A, new ArrayListMultimap(), ((User) this.A0T.get()).A17, Boolean.valueOf(this.A0P), this.A0V});
                C57331SlV c57331SlV = new C57331SlV();
                c57331SlV.A00 = ta7;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A0F = c57331SlV;
                if (A0E(this)) {
                    this.A0J = this.A09.A0l;
                }
                A09(this);
                if (string != null) {
                    this.A01 = A06(string);
                }
                Message message = this.A09;
                String str = message.A1f;
                ThreadKey threadKey2 = message.A0V;
                if (str == null || threadKey2 == null) {
                    E9N e9n = (E9N) C272118f.A01(65894);
                    ThreadKey threadKey3 = this.A09.A0V;
                    AnonymousClass066.A00(threadKey3);
                    e9n.AU7(threadKey3).observe(this, new C56255Rz7(this, 21));
                    i = 1330983134;
                } else {
                    if (C177538Vm.A00((C177538Vm) this.A0U.get(), this.A0B, this.A0I)) {
                        long jA0w = threadKey2.A0w();
                        Transformations.distinctUntilChanged(C5Rs.A00(new C22410AlA(str, C273418w.A0D(((C52480Po4) C1C7.A04(this.A04, 148320)).A01), 47), C21830Ab5.A00)).observe(this, new C56255Rz7(this, 18));
                        AbstractC272018e.A05(115074);
                        getContext();
                        C45040LLi c45040LLiA00 = N6T.A00(this.A04, null, str, jA0w);
                        c45040LLiA00.A01.observe(this, new C56255Rz7(this, 20));
                        C57331SlV c57331SlV2 = this.A0F;
                        if (c57331SlV2 == null) {
                            i = 1044999794;
                        } else if (c57331SlV2.A00() == null) {
                            i = -1027210940;
                        } else {
                            this.A03 = new C37556Hsp(new C59816Ty8(this, c45040LLiA00, 6));
                            E9N e9n2 = (E9N) C272118f.A01(65894);
                            ThreadKey threadKey32 = this.A09.A0V;
                            AnonymousClass066.A00(threadKey32);
                            e9n2.AU7(threadKey32).observe(this, new C56255Rz7(this, 21));
                            i = 1330983134;
                        }
                    }
                }
            }
        }
        C0DX.A08(i, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1523415473);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0409, viewGroup, false);
        LithoView lithoView = (LithoView) viewInflate.findViewById(R.id._name_removed__res_0x7f0b0c9c);
        this.A08 = lithoView;
        AnonymousClass066.A00(lithoView);
        C0DX.A08(1358087767, iA02);
        return viewInflate;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(719298416);
        super.onDestroyView();
        C93814aK c93814aK = this.A05;
        if (c93814aK != null) {
            c93814aK.A04();
        }
        C0DX.A08(1603930167, iA02);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putInt(AbstractC22351AkC.A00(191), this.A01);
        bundle.putParcelable("thread_theme_info_key", this.A0K);
        bundle.putBoolean("has_user_removed_reaction", this.A0M);
        bundle.putParcelable("thread_customization", this.A0A);
    }

    @Override // com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        this.A05 = ((C186188pa) this.A0Z.get()).A00(getContext());
        FrameLayout frameLayout = (FrameLayout) AbstractC07540Bh.A02(this.mView, R.id._name_removed__res_0x7f0b01e9);
        this.A02 = frameLayout;
        frameLayout.setAlpha(0.0f);
        if (this.A02.getLayoutParams() != null) {
            this.A02.getLayoutParams().height = C18O.A08(getContext()).heightPixels;
        }
        this.A02.setOnClickListener(new TXt(this, 9));
    }
}
