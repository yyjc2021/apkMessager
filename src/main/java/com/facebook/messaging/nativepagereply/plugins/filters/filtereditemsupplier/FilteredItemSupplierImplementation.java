package com.facebook.messaging.nativepagereply.plugins.filters.filtereditemsupplier;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.model.threads.ThreadsCollection;
import com.facebook.messaging.nativepagereply.plugins.filters.filtereditemsupplier.FilteredItemSupplierImplementation;
import com.facebook.messaging.service.model.virtualfolders.FetchVirtualFolderThreadsResult;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import p000X.AbstractC12100Xa;
import p000X.AbstractC272018e;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C117705g8;
import p000X.C188458uW;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C2N6;
import p000X.C34692Gdk;
import p000X.C35611gH;
import p000X.C35641gK;
import p000X.C37141j1;
import p000X.C3SB;
import p000X.C4LY;
import p000X.C61612qq;
import p000X.C70213Jw;
import p000X.EnumC37081iu;
import p000X.EnumC57382hd;

/* loaded from: classes2.dex */
public final class FilteredItemSupplierImplementation implements CallerContextable {
    public int A00;
    public FetchVirtualFolderThreadsResult A01;
    public C37141j1 A02;
    public EnumC37081iu A03;
    public EnumC37081iu A04;
    public final Context A05;
    public final FbUserSession A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C35611gH A09;
    public final C35641gK A0A;
    public final C117705g8 A0B;
    public final C0K4 A0C;
    public final C3SB A0D;

    /* JADX WARN: Type inference failed for: r2v0, types: [X.3SB, X.4LY] */
    public FilteredItemSupplierImplementation(Context context, FbUserSession fbUserSession, C35611gH c35611gH, C35641gK c35641gK) {
        C24750yX.A0J(c35611gH, fbUserSession);
        C24750yX.A0G(context, 4);
        this.A0A = c35641gK;
        this.A09 = c35611gH;
        this.A06 = fbUserSession;
        this.A05 = context;
        ?? r2 = new C4LY() { // from class: X.3SB
            @Override // p000X.C4LY
            public void COe(C28E c28e, String str) {
                FilteredItemSupplierImplementation.A00(this.A00, C0RG.A00);
            }
        };
        this.A0D = r2;
        EnumC37081iu enumC37081iu = EnumC37081iu.A02;
        this.A03 = enumC37081iu;
        this.A04 = enumC37081iu;
        AbstractC272018e.A05(49468);
        this.A0B = new C117705g8(fbUserSession, context);
        this.A08 = C273318u.A00(210);
        this.A0C = AnonymousClass016.A01(new C188458uW(this, 41));
        this.A07 = C273518x.A00(16789);
        AbstractC272018e.A0F((C61612qq) C273418w.A0D(this.A08));
        try {
            C37141j1 c37141j1 = new C37141j1(context, fbUserSession, r2);
            AbstractC272018e.A0D();
            this.A02 = c37141j1;
            this.A0B.A02 = new C34692Gdk(this, 8);
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    public static final void A00(FilteredItemSupplierImplementation filteredItemSupplierImplementation, Integer num) {
        EnumC57382hd enumC57382hd;
        ThreadsCollection threadsCollectionA01;
        ImmutableList immutableList;
        ThreadSummary threadSummary;
        filteredItemSupplierImplementation.A09.A00("FILTERED_THREAD_LIST", "filtered thread list loading started");
        long j = -1;
        if (num == C0RG.A01) {
            FetchVirtualFolderThreadsResult fetchVirtualFolderThreadsResult = filteredItemSupplierImplementation.A01;
            if (fetchVirtualFolderThreadsResult != null && (threadsCollectionA01 = fetchVirtualFolderThreadsResult.A01()) != null && (immutableList = threadsCollectionA01.A01) != null && (threadSummary = (ThreadSummary) AbstractC12100Xa.A0X(immutableList)) != null) {
                j = threadSummary.A0N;
            }
            j--;
        }
        HashSet hashSetA0x = AnonymousClass001.A0x();
        switch (filteredItemSupplierImplementation.A0A.A01().ordinal()) {
            case 4:
                enumC57382hd = EnumC57382hd.A05;
                break;
            case 5:
                enumC57382hd = EnumC57382hd.A08;
                break;
            case 6:
                enumC57382hd = EnumC57382hd.A04;
                break;
            case 7:
                enumC57382hd = EnumC57382hd.A02;
                break;
            case 8:
                enumC57382hd = EnumC57382hd.A0I;
                break;
            case 9:
                enumC57382hd = EnumC57382hd.A03;
                break;
            case 10:
                enumC57382hd = EnumC57382hd.A0H;
                break;
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            default:
                throw new IllegalArgumentException();
            case 17:
                enumC57382hd = EnumC57382hd.A09;
                break;
            case 18:
                enumC57382hd = EnumC57382hd.A0C;
                break;
            case 19:
                enumC57382hd = EnumC57382hd.A0B;
                break;
            case 20:
                enumC57382hd = EnumC57382hd.A0D;
                break;
            case 21:
                enumC57382hd = EnumC57382hd.A0A;
                break;
        }
        C2N6.A07(num, "loadType");
        if (!hashSetA0x.contains("loadType")) {
            hashSetA0x = C18O.A0s("loadType", hashSetA0x);
        }
        filteredItemSupplierImplementation.A0B.A00(new C70213Jw(enumC57382hd, num, hashSetA0x, j));
    }
}
