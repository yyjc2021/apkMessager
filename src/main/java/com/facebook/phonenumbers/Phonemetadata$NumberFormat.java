package com.facebook.phonenumbers;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.ArrayList;
import java.util.List;
import p000X.C18N;

/* loaded from: classes4.dex */
public class Phonemetadata$NumberFormat implements Externalizable {
    public static final long serialVersionUID = 1;
    public boolean hasDomesticCarrierCodeFormattingRule;
    public boolean hasFormat;
    public boolean hasNationalPrefixFormattingRule;
    public boolean hasNationalPrefixOptionalWhenFormatting;
    public boolean hasPattern;
    public String pattern_ = "";
    public String format_ = "";
    public List leadingDigitsPattern_ = new ArrayList();
    public String nationalPrefixFormattingRule_ = "";
    public boolean nationalPrefixOptionalWhenFormatting_ = false;
    public String domesticCarrierCodeFormattingRule_ = "";

    public Phonemetadata$NumberFormat mergeFrom(Phonemetadata$NumberFormat phonemetadata$NumberFormat) {
        if (phonemetadata$NumberFormat.hasPattern) {
            String str = phonemetadata$NumberFormat.pattern_;
            this.hasPattern = true;
            this.pattern_ = str;
        }
        if (phonemetadata$NumberFormat.hasFormat) {
            String str2 = phonemetadata$NumberFormat.format_;
            this.hasFormat = true;
            this.format_ = str2;
        }
        int size = phonemetadata$NumberFormat.leadingDigitsPattern_.size();
        for (int i = 0; i < size; i++) {
            Object obj = phonemetadata$NumberFormat.leadingDigitsPattern_.get(i);
            if (obj == null) {
                throw new NullPointerException();
            }
            this.leadingDigitsPattern_.add(obj);
        }
        if (phonemetadata$NumberFormat.hasNationalPrefixFormattingRule) {
            String str3 = phonemetadata$NumberFormat.nationalPrefixFormattingRule_;
            this.hasNationalPrefixFormattingRule = true;
            this.nationalPrefixFormattingRule_ = str3;
        }
        if (phonemetadata$NumberFormat.hasDomesticCarrierCodeFormattingRule) {
            String str4 = phonemetadata$NumberFormat.domesticCarrierCodeFormattingRule_;
            this.hasDomesticCarrierCodeFormattingRule = true;
            this.domesticCarrierCodeFormattingRule_ = str4;
        }
        boolean z = phonemetadata$NumberFormat.nationalPrefixOptionalWhenFormatting_;
        this.hasNationalPrefixOptionalWhenFormatting = true;
        this.nationalPrefixOptionalWhenFormatting_ = z;
        return this;
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        String utf = objectInput.readUTF();
        this.hasPattern = true;
        this.pattern_ = utf;
        String utf2 = objectInput.readUTF();
        this.hasFormat = true;
        this.format_ = utf2;
        int i = objectInput.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            this.leadingDigitsPattern_.add(objectInput.readUTF());
        }
        if (objectInput.readBoolean()) {
            String utf3 = objectInput.readUTF();
            this.hasNationalPrefixFormattingRule = true;
            this.nationalPrefixFormattingRule_ = utf3;
        }
        if (objectInput.readBoolean()) {
            String utf4 = objectInput.readUTF();
            this.hasDomesticCarrierCodeFormattingRule = true;
            this.domesticCarrierCodeFormattingRule_ = utf4;
        }
        boolean z = objectInput.readBoolean();
        this.hasNationalPrefixOptionalWhenFormatting = true;
        this.nationalPrefixOptionalWhenFormatting_ = z;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeUTF(this.pattern_);
        objectOutput.writeUTF(this.format_);
        int size = this.leadingDigitsPattern_.size();
        objectOutput.writeInt(size);
        for (int i = 0; i < size; i++) {
            objectOutput.writeUTF(C18N.A0w(this.leadingDigitsPattern_, i));
        }
        objectOutput.writeBoolean(this.hasNationalPrefixFormattingRule);
        if (this.hasNationalPrefixFormattingRule) {
            objectOutput.writeUTF(this.nationalPrefixFormattingRule_);
        }
        objectOutput.writeBoolean(this.hasDomesticCarrierCodeFormattingRule);
        if (this.hasDomesticCarrierCodeFormattingRule) {
            objectOutput.writeUTF(this.domesticCarrierCodeFormattingRule_);
        }
        objectOutput.writeBoolean(this.nationalPrefixOptionalWhenFormatting_);
    }
}
