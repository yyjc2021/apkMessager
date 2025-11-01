package com.mapbox.mapboxsdk.style.types;

import java.util.Arrays;
import p000X.AbstractC10760Rg;

/* loaded from: classes10.dex */
public class Formatted {
    public final FormattedSection[] formattedSections;

    public Formatted(FormattedSection... formattedSectionArr) {
        this.formattedSections = formattedSectionArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.formattedSections, ((Formatted) obj).formattedSections);
    }

    public FormattedSection[] getFormattedSections() {
        return this.formattedSections;
    }

    public int hashCode() {
        return Arrays.hashCode(this.formattedSections);
    }

    public Object[] toArray() {
        Object[] objArr = new Object[this.formattedSections.length];
        int i = 0;
        while (true) {
            FormattedSection[] formattedSectionArr = this.formattedSections;
            if (i >= formattedSectionArr.length) {
                return objArr;
            }
            objArr[i] = formattedSectionArr[i].toArray();
            i++;
        }
    }

    public String toString() {
        return AbstractC10760Rg.A0a("Formatted{formattedSections=", Arrays.toString(this.formattedSections), '}');
    }
}
