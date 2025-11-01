package com.facebook.rsys.cowatch.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18P;
import p000X.C1RM;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class CowatchMediaTabModel {
    public static InterfaceC881448s CONVERTER = S1J.A00(27);
    public static long sMcfTypeId;
    public final boolean hasNextPage;
    public final boolean hasPerformedFirstFetch;
    public final boolean isUpdating;
    public final String logInfo;
    public final boolean needsFetchingNextPage;
    public final String query;
    public final CowatchComponentCollectionModel secondaryComponent;
    public final int source;
    public final ArrayList tabSections;
    public final String title;

    public CowatchMediaTabModel(String str, ArrayList arrayList, CowatchComponentCollectionModel cowatchComponentCollectionModel, String str2, int i, String str3, boolean z, boolean z2, boolean z3, boolean z4) {
        C1RM.A00(arrayList);
        AbstractC165627oS.A1Q(str2, i);
        AbstractC165607oQ.A1W(z);
        AbstractC165627oS.A1S(Boolean.valueOf(z2), z3);
        AbstractC165607oQ.A1W(z4);
        this.title = str;
        this.tabSections = arrayList;
        this.secondaryComponent = cowatchComponentCollectionModel;
        this.query = str2;
        this.source = i;
        this.logInfo = str3;
        this.hasPerformedFirstFetch = z;
        this.hasNextPage = z2;
        this.isUpdating = z3;
        this.needsFetchingNextPage = z4;
    }

    public static native CowatchMediaTabModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CowatchMediaTabModel) {
                CowatchMediaTabModel cowatchMediaTabModel = (CowatchMediaTabModel) obj;
                String str = this.title;
                String str2 = cowatchMediaTabModel.title;
                if (str != null ? str.equals(str2) : str2 == null) {
                    if (this.tabSections.equals(cowatchMediaTabModel.tabSections)) {
                        CowatchComponentCollectionModel cowatchComponentCollectionModel = this.secondaryComponent;
                        CowatchComponentCollectionModel cowatchComponentCollectionModel2 = cowatchMediaTabModel.secondaryComponent;
                        if (cowatchComponentCollectionModel == null) {
                            if (cowatchComponentCollectionModel2 != null) {
                                return false;
                            }
                        } else if (cowatchComponentCollectionModel.equals(cowatchComponentCollectionModel2)) {
                        }
                        if (this.query.equals(cowatchMediaTabModel.query) && this.source == cowatchMediaTabModel.source) {
                            String str3 = this.logInfo;
                            String str4 = cowatchMediaTabModel.logInfo;
                            if (str3 == null) {
                                if (str4 != null) {
                                    return false;
                                }
                            } else if (str3.equals(str4)) {
                            }
                            if (this.hasPerformedFirstFetch != cowatchMediaTabModel.hasPerformedFirstFetch || this.hasNextPage != cowatchMediaTabModel.hasNextPage || this.isUpdating != cowatchMediaTabModel.isUpdating || this.needsFetchingNextPage != cowatchMediaTabModel.needsFetchingNextPage) {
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
        return ((((((((((AnonymousClass001.A04(this.query, (AnonymousClass002.A03(this.tabSections, (527 + C18P.A05(this.title)) * 31) + AnonymousClass001.A00(this.secondaryComponent)) * 31) + this.source) * 31) + AbstractC93734aB.A04(this.logInfo)) * 31) + (this.hasPerformedFirstFetch ? 1 : 0)) * 31) + (this.hasNextPage ? 1 : 0)) * 31) + (this.isUpdating ? 1 : 0)) * 31) + (this.needsFetchingNextPage ? 1 : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CowatchMediaTabModel{title=");
        sbA0k.append(this.title);
        sbA0k.append(",tabSections=");
        sbA0k.append(this.tabSections);
        sbA0k.append(",secondaryComponent=");
        sbA0k.append(this.secondaryComponent);
        sbA0k.append(",query=");
        sbA0k.append(this.query);
        sbA0k.append(",source=");
        sbA0k.append(this.source);
        sbA0k.append(",logInfo=");
        sbA0k.append(this.logInfo);
        sbA0k.append(",hasPerformedFirstFetch=");
        sbA0k.append(this.hasPerformedFirstFetch);
        sbA0k.append(",hasNextPage=");
        sbA0k.append(this.hasNextPage);
        sbA0k.append(",isUpdating=");
        sbA0k.append(this.isUpdating);
        sbA0k.append(",needsFetchingNextPage=");
        return AbstractC165647oU.A0c(sbA0k, this.needsFetchingNextPage);
    }
}
