package com.facebook.rsys.cowatch.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18P;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class CowatchComponentCollectionModel {
    public static InterfaceC881448s CONVERTER = S1J.A00(17);
    public static long sMcfTypeId;
    public final ArrayList childrenComponentList;
    public final int componentCollectionType;
    public final String componentDescription;
    public final String componentId;
    public final String componentSubtitle;
    public final String componentTitle;
    public final boolean hasNextPage;
    public final boolean hasPerformedFirstFetch;
    public final boolean isUpdating;
    public final String logInfo;
    public final ArrayList mediaList;
    public final boolean needsFetchingNextPage;
    public final String parentComponentId;
    public final String renderingStyles;

    public CowatchComponentCollectionModel(String str, String str2, String str3, String str4, String str5, ArrayList arrayList, ArrayList arrayList2, int i, boolean z, boolean z2, boolean z3, String str6, boolean z4, String str7) {
        AbstractC165617oR.A1Y(str, str2, arrayList);
        AbstractC165627oS.A1Q(arrayList2, i);
        AbstractC165607oQ.A1W(z);
        AbstractC165627oS.A1S(Boolean.valueOf(z2), z3);
        AbstractC165607oQ.A1W(z4);
        this.componentId = str;
        this.parentComponentId = str2;
        this.componentTitle = str3;
        this.componentSubtitle = str4;
        this.componentDescription = str5;
        this.mediaList = arrayList;
        this.childrenComponentList = arrayList2;
        this.componentCollectionType = i;
        this.hasPerformedFirstFetch = z;
        this.hasNextPage = z2;
        this.isUpdating = z3;
        this.logInfo = str6;
        this.needsFetchingNextPage = z4;
        this.renderingStyles = str7;
    }

    public static native CowatchComponentCollectionModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CowatchComponentCollectionModel) {
                CowatchComponentCollectionModel cowatchComponentCollectionModel = (CowatchComponentCollectionModel) obj;
                if (this.componentId.equals(cowatchComponentCollectionModel.componentId) && this.parentComponentId.equals(cowatchComponentCollectionModel.parentComponentId)) {
                    String str = this.componentTitle;
                    String str2 = cowatchComponentCollectionModel.componentTitle;
                    if (str != null ? str.equals(str2) : str2 == null) {
                        String str3 = this.componentSubtitle;
                        String str4 = cowatchComponentCollectionModel.componentSubtitle;
                        if (str3 == null) {
                            if (str4 != null) {
                                return false;
                            }
                        } else if (str3.equals(str4)) {
                        }
                        String str5 = this.componentDescription;
                        String str6 = cowatchComponentCollectionModel.componentDescription;
                        if (str5 == null) {
                            if (str6 != null) {
                                return false;
                            }
                        } else if (str5.equals(str6)) {
                        }
                        if (this.mediaList.equals(cowatchComponentCollectionModel.mediaList) && this.childrenComponentList.equals(cowatchComponentCollectionModel.childrenComponentList) && this.componentCollectionType == cowatchComponentCollectionModel.componentCollectionType && this.hasPerformedFirstFetch == cowatchComponentCollectionModel.hasPerformedFirstFetch && this.hasNextPage == cowatchComponentCollectionModel.hasNextPage && this.isUpdating == cowatchComponentCollectionModel.isUpdating) {
                            String str7 = this.logInfo;
                            String str8 = cowatchComponentCollectionModel.logInfo;
                            if (str7 == null) {
                                if (str8 != null) {
                                    return false;
                                }
                            } else if (str7.equals(str8)) {
                            }
                            if (this.needsFetchingNextPage == cowatchComponentCollectionModel.needsFetchingNextPage) {
                                String str9 = this.renderingStyles;
                                String str10 = cowatchComponentCollectionModel.renderingStyles;
                                if (str9 == null) {
                                    if (str10 != null) {
                                        return false;
                                    }
                                } else if (str9.equals(str10)) {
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
        return ((((((((((((AnonymousClass002.A03(this.childrenComponentList, AnonymousClass002.A03(this.mediaList, (((((AnonymousClass001.A04(this.parentComponentId, AnonymousClass001.A04(this.componentId, 527)) + C18P.A05(this.componentTitle)) * 31) + C18P.A05(this.componentSubtitle)) * 31) + C18P.A05(this.componentDescription)) * 31)) + this.componentCollectionType) * 31) + (this.hasPerformedFirstFetch ? 1 : 0)) * 31) + (this.hasNextPage ? 1 : 0)) * 31) + (this.isUpdating ? 1 : 0)) * 31) + C18P.A05(this.logInfo)) * 31) + (this.needsFetchingNextPage ? 1 : 0)) * 31) + AbstractC93734aB.A04(this.renderingStyles);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CowatchComponentCollectionModel{componentId=");
        sbA0k.append(this.componentId);
        sbA0k.append(",parentComponentId=");
        sbA0k.append(this.parentComponentId);
        sbA0k.append(",componentTitle=");
        sbA0k.append(this.componentTitle);
        sbA0k.append(",componentSubtitle=");
        sbA0k.append(this.componentSubtitle);
        sbA0k.append(",componentDescription=");
        sbA0k.append(this.componentDescription);
        sbA0k.append(",mediaList=");
        sbA0k.append(this.mediaList);
        sbA0k.append(",childrenComponentList=");
        sbA0k.append(this.childrenComponentList);
        sbA0k.append(",componentCollectionType=");
        sbA0k.append(this.componentCollectionType);
        sbA0k.append(",hasPerformedFirstFetch=");
        sbA0k.append(this.hasPerformedFirstFetch);
        sbA0k.append(",hasNextPage=");
        sbA0k.append(this.hasNextPage);
        sbA0k.append(",isUpdating=");
        sbA0k.append(this.isUpdating);
        sbA0k.append(",logInfo=");
        sbA0k.append(this.logInfo);
        sbA0k.append(",needsFetchingNextPage=");
        sbA0k.append(this.needsFetchingNextPage);
        sbA0k.append(",renderingStyles=");
        return AbstractC165647oU.A0b(this.renderingStyles, sbA0k);
    }
}
