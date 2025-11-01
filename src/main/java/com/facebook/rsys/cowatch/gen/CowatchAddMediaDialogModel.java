package com.facebook.rsys.cowatch.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC22364AkP;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18N;
import p000X.C18P;
import p000X.C1RM;
import p000X.C51284OpR;
import p000X.InterfaceC881448s;

/* loaded from: classes10.dex */
public class CowatchAddMediaDialogModel {
    public static InterfaceC881448s CONVERTER = C51284OpR.A00(8);
    public static long sMcfTypeId;
    public final boolean amdLaunchedFromPromotion;
    public final int currentPageType;
    public final CowatchMediaTabModel fypTab;
    public final boolean hasEverBeenOpened;
    public final boolean isLoading;
    public final ArrayList logs;
    public final String requestedInitialTabId;
    public final CowatchMediaTabModel searchTab;
    public final long selectedTabIndex;
    public final ArrayList tabs;

    public CowatchAddMediaDialogModel(boolean z, boolean z2, String str, boolean z3, long j, CowatchMediaTabModel cowatchMediaTabModel, ArrayList arrayList, CowatchMediaTabModel cowatchMediaTabModel2, int i, ArrayList arrayList2) {
        AbstractC165627oS.A1S(Boolean.valueOf(z), z2);
        AbstractC165607oQ.A1W(z3);
        C1RM.A00(Long.valueOf(j));
        AbstractC165627oS.A1Q(arrayList, i);
        C1RM.A00(arrayList2);
        this.hasEverBeenOpened = z;
        this.isLoading = z2;
        this.requestedInitialTabId = str;
        this.amdLaunchedFromPromotion = z3;
        this.selectedTabIndex = j;
        this.searchTab = cowatchMediaTabModel;
        this.tabs = arrayList;
        this.fypTab = cowatchMediaTabModel2;
        this.currentPageType = i;
        this.logs = arrayList2;
    }

    public static native CowatchAddMediaDialogModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CowatchAddMediaDialogModel) {
                CowatchAddMediaDialogModel cowatchAddMediaDialogModel = (CowatchAddMediaDialogModel) obj;
                if (this.hasEverBeenOpened == cowatchAddMediaDialogModel.hasEverBeenOpened && this.isLoading == cowatchAddMediaDialogModel.isLoading) {
                    String str = this.requestedInitialTabId;
                    String str2 = cowatchAddMediaDialogModel.requestedInitialTabId;
                    if (str != null ? str.equals(str2) : str2 == null) {
                        if (this.amdLaunchedFromPromotion == cowatchAddMediaDialogModel.amdLaunchedFromPromotion && this.selectedTabIndex == cowatchAddMediaDialogModel.selectedTabIndex) {
                            CowatchMediaTabModel cowatchMediaTabModel = this.searchTab;
                            CowatchMediaTabModel cowatchMediaTabModel2 = cowatchAddMediaDialogModel.searchTab;
                            if (cowatchMediaTabModel == null) {
                                if (cowatchMediaTabModel2 != null) {
                                    return false;
                                }
                            } else if (cowatchMediaTabModel.equals(cowatchMediaTabModel2)) {
                            }
                            if (this.tabs.equals(cowatchAddMediaDialogModel.tabs)) {
                                CowatchMediaTabModel cowatchMediaTabModel3 = this.fypTab;
                                CowatchMediaTabModel cowatchMediaTabModel4 = cowatchAddMediaDialogModel.fypTab;
                                if (cowatchMediaTabModel3 == null) {
                                    if (cowatchMediaTabModel4 != null) {
                                        return false;
                                    }
                                } else if (cowatchMediaTabModel3.equals(cowatchMediaTabModel4)) {
                                }
                                if (this.currentPageType != cowatchAddMediaDialogModel.currentPageType || !this.logs.equals(cowatchAddMediaDialogModel.logs)) {
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.logs, (((AnonymousClass002.A03(this.tabs, (AbstractC22364AkP.A00(this.selectedTabIndex, (((((((527 + (this.hasEverBeenOpened ? 1 : 0)) * 31) + (this.isLoading ? 1 : 0)) * 31) + C18P.A05(this.requestedInitialTabId)) * 31) + (this.amdLaunchedFromPromotion ? 1 : 0)) * 31) + AnonymousClass001.A00(this.searchTab)) * 31) + AbstractC93734aB.A02(this.fypTab)) * 31) + this.currentPageType) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CowatchAddMediaDialogModel{hasEverBeenOpened=");
        sbA0k.append(this.hasEverBeenOpened);
        sbA0k.append(",isLoading=");
        sbA0k.append(this.isLoading);
        sbA0k.append(",requestedInitialTabId=");
        sbA0k.append(this.requestedInitialTabId);
        sbA0k.append(",amdLaunchedFromPromotion=");
        sbA0k.append(this.amdLaunchedFromPromotion);
        sbA0k.append(",selectedTabIndex=");
        sbA0k.append(this.selectedTabIndex);
        sbA0k.append(",searchTab=");
        sbA0k.append(this.searchTab);
        sbA0k.append(",tabs=");
        sbA0k.append(this.tabs);
        sbA0k.append(",fypTab=");
        sbA0k.append(this.fypTab);
        sbA0k.append(",currentPageType=");
        sbA0k.append(this.currentPageType);
        sbA0k.append(",logs=");
        return AbstractC165637oT.A0v(this.logs, sbA0k);
    }
}
