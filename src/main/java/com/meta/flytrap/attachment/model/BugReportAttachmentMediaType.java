package com.meta.flytrap.attachment.model;

import kotlin.enums.EnumEntries;
import kotlinx.serialization.Serializable;
import p000X.AbstractC269016z;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C47R;
import p000X.OOX;

@Serializable
/* loaded from: classes9.dex */
public final class BugReportAttachmentMediaType extends Enum {
    public static final C0K4 A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ BugReportAttachmentMediaType[] A02;
    public static final BugReportAttachmentMediaType A03;
    public static final BugReportAttachmentMediaType A04;
    public static final BugReportAttachmentMediaType A05;
    public static final Companion Companion;

    public final class Companion {
        public final C47R serializer() {
            return (C47R) BugReportAttachmentMediaType.A00.getValue();
        }
    }

    static {
        BugReportAttachmentMediaType bugReportAttachmentMediaType = new BugReportAttachmentMediaType("NON_MEDIA", 0);
        A03 = bugReportAttachmentMediaType;
        BugReportAttachmentMediaType bugReportAttachmentMediaType2 = new BugReportAttachmentMediaType("SCREENSHOT", 1);
        A04 = bugReportAttachmentMediaType2;
        BugReportAttachmentMediaType bugReportAttachmentMediaType3 = new BugReportAttachmentMediaType("VIDEO", 2);
        A05 = bugReportAttachmentMediaType3;
        BugReportAttachmentMediaType[] bugReportAttachmentMediaTypeArr = {bugReportAttachmentMediaType, bugReportAttachmentMediaType2, bugReportAttachmentMediaType3};
        A02 = bugReportAttachmentMediaTypeArr;
        A01 = AbstractC269016z.A00(bugReportAttachmentMediaTypeArr);
        Companion = new Companion();
        A00 = AnonymousClass016.A00(C0RG.A01, OOX.A00);
    }

    public BugReportAttachmentMediaType(String str, int i) {
        super(str, i);
    }

    public static BugReportAttachmentMediaType valueOf(String str) {
        return (BugReportAttachmentMediaType) Enum.valueOf(BugReportAttachmentMediaType.class, str);
    }

    public static BugReportAttachmentMediaType[] values() {
        return (BugReportAttachmentMediaType[]) A02.clone();
    }
}
