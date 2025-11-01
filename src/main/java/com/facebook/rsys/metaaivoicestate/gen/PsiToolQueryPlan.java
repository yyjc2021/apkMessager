package com.facebook.rsys.metaaivoicestate.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C1RM;
import p000X.DIA;
import p000X.InterfaceC881448s;

/* loaded from: classes6.dex */
public class PsiToolQueryPlan {
    public static InterfaceC881448s CONVERTER = new DIA(6);
    public static long sMcfTypeId;
    public final Integer contextWindowAbove;
    public final Integer contextWindowBelow;
    public final ArrayList conversations;
    public final Integer distanceThreshold;
    public final Integer includeLastNMessages;
    public final Integer maxRelevant;
    public final Integer maxRelevantPerQuery;
    public final Integer maxTotal;
    public final Integer minRelevantPerQuery;
    public final ArrayList queries;
    public final Integer queryScope;
    public final String queryType;
    public final Long timeEnd;
    public final Long timeStart;

    public PsiToolQueryPlan(ArrayList arrayList, ArrayList arrayList2, Long l, Long l2, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9, String str) {
        C1RM.A00(arrayList);
        C1RM.A00(arrayList2);
        this.conversations = arrayList;
        this.queries = arrayList2;
        this.timeStart = l;
        this.timeEnd = l2;
        this.maxRelevant = num;
        this.maxRelevantPerQuery = num2;
        this.minRelevantPerQuery = num3;
        this.distanceThreshold = num4;
        this.contextWindowAbove = num5;
        this.contextWindowBelow = num6;
        this.includeLastNMessages = num7;
        this.maxTotal = num8;
        this.queryScope = num9;
        this.queryType = str;
    }

    public static native PsiToolQueryPlan createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PsiToolQueryPlan) {
                PsiToolQueryPlan psiToolQueryPlan = (PsiToolQueryPlan) obj;
                if (this.conversations.equals(psiToolQueryPlan.conversations) && this.queries.equals(psiToolQueryPlan.queries)) {
                    Long l = this.timeStart;
                    Long l2 = psiToolQueryPlan.timeStart;
                    if (l != null ? l.equals(l2) : l2 == null) {
                        Long l3 = this.timeEnd;
                        Long l4 = psiToolQueryPlan.timeEnd;
                        if (l3 == null) {
                            if (l4 != null) {
                                return false;
                            }
                        } else if (l3.equals(l4)) {
                        }
                        Integer num = this.maxRelevant;
                        Integer num2 = psiToolQueryPlan.maxRelevant;
                        if (num == null) {
                            if (num2 != null) {
                                return false;
                            }
                        } else if (num.equals(num2)) {
                        }
                        Integer num3 = this.maxRelevantPerQuery;
                        Integer num4 = psiToolQueryPlan.maxRelevantPerQuery;
                        if (num3 == null) {
                            if (num4 != null) {
                                return false;
                            }
                        } else if (num3.equals(num4)) {
                        }
                        Integer num5 = this.minRelevantPerQuery;
                        Integer num6 = psiToolQueryPlan.minRelevantPerQuery;
                        if (num5 == null) {
                            if (num6 != null) {
                                return false;
                            }
                        } else if (num5.equals(num6)) {
                        }
                        Integer num7 = this.distanceThreshold;
                        Integer num8 = psiToolQueryPlan.distanceThreshold;
                        if (num7 == null) {
                            if (num8 != null) {
                                return false;
                            }
                        } else if (num7.equals(num8)) {
                        }
                        Integer num9 = this.contextWindowAbove;
                        Integer num10 = psiToolQueryPlan.contextWindowAbove;
                        if (num9 == null) {
                            if (num10 != null) {
                                return false;
                            }
                        } else if (num9.equals(num10)) {
                        }
                        Integer num11 = this.contextWindowBelow;
                        Integer num12 = psiToolQueryPlan.contextWindowBelow;
                        if (num11 == null) {
                            if (num12 != null) {
                                return false;
                            }
                        } else if (num11.equals(num12)) {
                        }
                        Integer num13 = this.includeLastNMessages;
                        Integer num14 = psiToolQueryPlan.includeLastNMessages;
                        if (num13 == null) {
                            if (num14 != null) {
                                return false;
                            }
                        } else if (num13.equals(num14)) {
                        }
                        Integer num15 = this.maxTotal;
                        Integer num16 = psiToolQueryPlan.maxTotal;
                        if (num15 == null) {
                            if (num16 != null) {
                                return false;
                            }
                        } else if (num15.equals(num16)) {
                        }
                        Integer num17 = this.queryScope;
                        Integer num18 = psiToolQueryPlan.queryScope;
                        if (num17 == null) {
                            if (num18 != null) {
                                return false;
                            }
                        } else if (num17.equals(num18)) {
                        }
                        String str = this.queryType;
                        String str2 = psiToolQueryPlan.queryType;
                        if (str == null) {
                            if (str2 != null) {
                                return false;
                            }
                        } else if (str.equals(str2)) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((((((((((((((AnonymousClass002.A03(this.queries, AnonymousClass002.A03(this.conversations, 527)) + AnonymousClass001.A00(this.timeStart)) * 31) + AnonymousClass001.A00(this.timeEnd)) * 31) + AnonymousClass001.A00(this.maxRelevant)) * 31) + AnonymousClass001.A00(this.maxRelevantPerQuery)) * 31) + AnonymousClass001.A00(this.minRelevantPerQuery)) * 31) + AnonymousClass001.A00(this.distanceThreshold)) * 31) + AnonymousClass001.A00(this.contextWindowAbove)) * 31) + AnonymousClass001.A00(this.contextWindowBelow)) * 31) + AnonymousClass001.A00(this.includeLastNMessages)) * 31) + AnonymousClass001.A00(this.maxTotal)) * 31) + AnonymousClass001.A00(this.queryScope)) * 31) + AbstractC93734aB.A04(this.queryType);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PsiToolQueryPlan{conversations=");
        sbA0k.append(this.conversations);
        sbA0k.append(",queries=");
        sbA0k.append(this.queries);
        sbA0k.append(",timeStart=");
        sbA0k.append(this.timeStart);
        sbA0k.append(",timeEnd=");
        sbA0k.append(this.timeEnd);
        sbA0k.append(",maxRelevant=");
        sbA0k.append(this.maxRelevant);
        sbA0k.append(",maxRelevantPerQuery=");
        sbA0k.append(this.maxRelevantPerQuery);
        sbA0k.append(",minRelevantPerQuery=");
        sbA0k.append(this.minRelevantPerQuery);
        sbA0k.append(",distanceThreshold=");
        sbA0k.append(this.distanceThreshold);
        sbA0k.append(",contextWindowAbove=");
        sbA0k.append(this.contextWindowAbove);
        sbA0k.append(",contextWindowBelow=");
        sbA0k.append(this.contextWindowBelow);
        sbA0k.append(",includeLastNMessages=");
        sbA0k.append(this.includeLastNMessages);
        sbA0k.append(",maxTotal=");
        sbA0k.append(this.maxTotal);
        sbA0k.append(",queryScope=");
        sbA0k.append(this.queryScope);
        sbA0k.append(",queryType=");
        return AbstractC165647oU.A0b(this.queryType, sbA0k);
    }
}
