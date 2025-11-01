package com.facebook.smartcapture.download;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.models.ModelLoader;
import java.util.concurrent.Executor;
import p000X.AbstractC22360AkL;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC44809L6o;
import p000X.AbstractC93754aD;
import p000X.C0NX;
import p000X.C0RU;
import p000X.C18960nH;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C44839L7x;
import p000X.C60842pM;
import p000X.InterfaceC55811Rq6;

/* loaded from: classes10.dex */
public final class FbVoltronAndNmlModulesDownloader implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44839L7x(78);
    public ModelLoader A00;
    public C0NX A01;
    public C60842pM A02;
    public Executor A03;

    public static final void A00(FbUserSession fbUserSession, FbVoltronAndNmlModulesDownloader fbVoltronAndNmlModulesDownloader) {
        fbVoltronAndNmlModulesDownloader.A02 = (C60842pM) C272118f.A01(16880);
        fbVoltronAndNmlModulesDownloader.A00 = (ModelLoader) AbstractC29061Hl.A06(fbUserSession, 131258);
        fbVoltronAndNmlModulesDownloader.A03 = (Executor) C272118f.A01(16398);
        fbVoltronAndNmlModulesDownloader.A01 = (C0NX) AbstractC272018e.A05(66216);
    }

    public static final void A01(FbVoltronAndNmlModulesDownloader fbVoltronAndNmlModulesDownloader, InterfaceC55811Rq6 interfaceC55811Rq6, Throwable th) {
        C18960nH.A0E(AbstractC44809L6o.A00(87), "Failed to download ID Detector model via NML");
        C0NX c0nx = fbVoltronAndNmlModulesDownloader.A01;
        if (c0nx == null) {
            C24750yX.A0O("unexpectedEventReporter");
            throw C0RU.createAndThrow();
        }
        AbstractC93754aD.A1H(c0nx, AbstractC44809L6o.A00(393), th, 33888356);
        interfaceC55811Rq6.C1b();
    }

    public static final void A02(FbVoltronAndNmlModulesDownloader fbVoltronAndNmlModulesDownloader, InterfaceC55811Rq6 interfaceC55811Rq6, Throwable th) {
        C18960nH.A0E(AbstractC44809L6o.A00(87), "Failed to download OCR model(s) via NML");
        C0NX c0nx = fbVoltronAndNmlModulesDownloader.A01;
        if (c0nx == null) {
            C24750yX.A0O("unexpectedEventReporter");
            throw C0RU.createAndThrow();
        }
        AbstractC93754aD.A1H(c0nx, "download_ocr_binary", th, 33888356);
        interfaceC55811Rq6.C1b();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        AbstractC22360AkL.A0y(parcel);
    }
}
