package com.facebook.smartcapture.docauth;

import kotlin.enums.EnumEntries;
import p000X.AbstractC269016z;
import p000X.AbstractC36437HSs;

/* loaded from: classes10.dex */
public final class DocumentType extends Enum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DocumentType[] $VALUES;
    public static final DocumentType ID1 = new DocumentType("ID1", 0, "ID1");
    public static final DocumentType ID2 = new DocumentType("ID2", 1, "ID2");
    public static final DocumentType ID3 = new DocumentType("ID3", 2, "ID3");
    public final String type;

    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DocumentType.values().length];
            try {
                AbstractC36437HSs.A1T(DocumentType.ID1, iArr);
            } catch (NoSuchFieldError unused) {
            }
            try {
                AbstractC36437HSs.A1U(DocumentType.ID2, iArr);
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DocumentType.ID3.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final /* synthetic */ DocumentType[] $values() {
        return new DocumentType[]{ID1, ID2, ID3};
    }

    static {
        DocumentType[] documentTypeArr$values = $values();
        $VALUES = documentTypeArr$values;
        $ENTRIES = AbstractC269016z.A00(documentTypeArr$values);
    }

    public DocumentType(String str, int i, String str2) {
        super(str, i);
        this.type = str2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static DocumentType valueOf(String str) {
        return (DocumentType) Enum.valueOf(DocumentType.class, str);
    }

    public static DocumentType[] values() {
        return (DocumentType[]) $VALUES.clone();
    }

    public final String getType() {
        return this.type;
    }

    public final float getWidthToHeightRatio() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return 1.5857725f;
        }
        if (iOrdinal != 1) {
            return iOrdinal == 2 ? 1.4204545f : 1.5857725f;
        }
        return 1.418919f;
    }
}
