package com.facebook.messaging.sharing.broadcastflow.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.util.Map;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0M4;
import p000X.C18N;
import p000X.C18P;
import p000X.C18Q;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C271918d;
import p000X.C273418w;
import p000X.C32942Ffc;
import p000X.C34429GRe;
import p000X.C4GG;
import p000X.ECF;
import p000X.ECJ;
import p000X.EnumC32463FLf;
import p000X.GUZ;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class SendButtonStates implements Parcelable {
    public static final Parcelable.Creator CREATOR = GUZ.A01(66);
    public C0M4 A00 = C271918d.A00(68383);
    public ImmutableMap A01 = RegularImmutableMap.A03;

    public SendButtonStates() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static SendButtonStates A00(ThreadKey threadKey, SendButtonStates sendButtonStates, SendState sendState) {
        ImmutableMap immutableMap = sendButtonStates.A01;
        ImmutableMap.Builder builderA15 = ECF.A15();
        if (immutableMap.containsKey(threadKey)) {
            C4GG c4ggA0S = AbstractC93744aC.A0S(immutableMap);
            while (c4ggA0S.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(c4ggA0S);
                if (!entryA13.getKey().equals(threadKey)) {
                    builderA15.put(entryA13.getKey(), entryA13.getValue());
                }
            }
        } else {
            builderA15.putAll(immutableMap);
        }
        ImmutableMap immutableMapA16 = ECF.A16(builderA15, threadKey, sendState);
        SendButtonStates sendButtonStates2 = new SendButtonStates();
        sendButtonStates2.A00 = C271918d.A00(68383);
        sendButtonStates2.A01 = immutableMapA16;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return sendButtonStates2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x0059, code lost:
    
        return true;
     */
    /* JADX WARN: Removed duplicated region for block: B:57:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A01(EnumC32463FLf enumC32463FLf, C32942Ffc c32942Ffc, ImmutableMap immutableMap) {
        boolean z;
        if (enumC32463FLf == EnumC32463FLf.A06 || (enumC32463FLf != null && enumC32463FLf.isExternalShareSource)) {
            z = true;
        } else {
            z = false;
            if (enumC32463FLf == EnumC32463FLf.A05) {
            }
        }
        if (z) {
            return false;
        }
        C4GG c4ggA0S = AbstractC93744aC.A0S(immutableMap);
        int i = 0;
        while (true) {
            if (c4ggA0S.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(c4ggA0S);
                if (i > c32942Ffc.A00()) {
                    return false;
                }
                if (entryA13.getValue().equals(SendState.SENT) || entryA13.getValue().equals(SendState.UNDO) || entryA13.getValue().equals(SendState.OPEN)) {
                    if (c32942Ffc.A00() != -1 && i >= c32942Ffc.A00()) {
                        break;
                    }
                    i++;
                }
            } else if (c32942Ffc.A00() == -1 || i < c32942Ffc.A00()) {
                return false;
            }
        }
    }

    public static boolean A02(EnumC32463FLf enumC32463FLf, C34429GRe c34429GRe) {
        if (enumC32463FLf != EnumC32463FLf.A06 && ((enumC32463FLf == null || !enumC32463FLf.isExternalShareSource) && enumC32463FLf != EnumC32463FLf.A05)) {
            return false;
        }
        C273418w.A0G(c34429GRe.A04);
        if (!C18P.A1O()) {
            return C18N.A1X(C1CO.A08(), 36312956350503099L);
        }
        C273418w.A0G(c34429GRe.A04);
        return false;
    }

    public static boolean A03(EnumC32463FLf enumC32463FLf, C34429GRe c34429GRe, ImmutableMap immutableMap) {
        if (A02(enumC32463FLf, c34429GRe)) {
            return false;
        }
        C4GG c4ggA0S = AbstractC93744aC.A0S(immutableMap);
        int i = 0;
        while (c4ggA0S.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(c4ggA0S);
            if (i > c34429GRe.A04()) {
                return false;
            }
            if (entryA13.getValue().equals(SendState.SENT) || entryA13.getValue().equals(SendState.UNDO) || entryA13.getValue().equals(SendState.OPEN)) {
                if (c34429GRe.A05(i)) {
                    return true;
                }
                i++;
            }
        }
        return c34429GRe.A05(i);
    }

    public static boolean A04(EnumC32463FLf enumC32463FLf, C34429GRe c34429GRe, ImmutableMap immutableMap) {
        if (A02(enumC32463FLf, c34429GRe)) {
            return false;
        }
        C4GG c4ggA0S = AbstractC93744aC.A0S(immutableMap);
        int i = 0;
        while (c4ggA0S.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(c4ggA0S);
            if (i > c34429GRe.A04()) {
                return false;
            }
            ThreadKey threadKey = (ThreadKey) entryA13.getKey();
            if (threadKey.A1C() || threadKey.A17()) {
                if (entryA13.getValue().equals(SendState.SENT) || entryA13.getValue().equals(SendState.UNDO) || entryA13.getValue().equals(SendState.OPEN)) {
                    if (c34429GRe.A06(i)) {
                        return true;
                    }
                    i++;
                }
            }
        }
        return c34429GRe.A06(i);
    }

    public SendState A05(ThreadKey threadKey) {
        FbUserSession fbUserSessionA06 = C1BN.A06(C18Q.A09());
        this.A00.get();
        C24750yX.A0G(fbUserSessionA06, 0);
        ImmutableMap immutableMap = this.A01;
        if (immutableMap.containsKey(threadKey)) {
            immutableMap.get(threadKey);
        }
        if (immutableMap.containsKey(threadKey)) {
            immutableMap.get(threadKey);
        }
        return immutableMap.containsKey(threadKey) ? (SendState) immutableMap.get(threadKey) : SendState.SEND;
    }

    public ImmutableList A06(SendState sendState) {
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG c4ggA0S = AbstractC93744aC.A0S(this.A01);
        while (c4ggA0S.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(c4ggA0S);
            Object key = entryA13.getKey();
            if (entryA13.getValue() == sendState) {
                builderA0x.add(key);
            }
        }
        return builderA0x.build();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C4GG c4ggA0Y = ECJ.A0Y(parcel, this.A01);
        while (c4ggA0Y.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(c4ggA0Y);
            parcel.writeParcelable((Parcelable) entryA13.getKey(), i);
            parcel.writeParcelable((Parcelable) entryA13.getValue(), i);
        }
    }
}
